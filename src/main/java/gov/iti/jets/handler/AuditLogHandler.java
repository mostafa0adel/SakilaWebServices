package gov.iti.jets.handler;

import jakarta.xml.ws.LogicalMessage;
import jakarta.xml.ws.handler.LogicalHandler;
import jakarta.xml.ws.handler.LogicalMessageContext;
import jakarta.xml.ws.handler.MessageContext;

import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;

public class AuditLogHandler implements LogicalHandler<LogicalMessageContext> {

    @Override
    public boolean handleMessage(LogicalMessageContext ctx) {
        boolean outbound = Boolean.TRUE.equals(
                ctx.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY)
        );

        print(outbound ? "RESPONSE" : "REQUEST", ctx);
        return true;
    }

    @Override
    public boolean handleFault(LogicalMessageContext ctx) {
        print("FAULT", ctx);
        return true;
    }

    @Override
    public void close(MessageContext ctx) {}

    // ── Helper ─────────────────────────────────────────────

    private void print(String direction, LogicalMessageContext ctx) {
        String payload = extractPayload(ctx.getMessage());

        System.out.println("=== LOGICAL SOAP " + direction + " ===");
        System.out.println(payload);
        System.out.println("=".repeat(60));
    }

    private String extractPayload(LogicalMessage message) {
        try {
            Source payloadSource = message.getPayload();

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            StringWriter writer = new StringWriter();

            transformer.transform(payloadSource, new StreamResult(writer));

            return writer.toString();
        } catch (Exception e) {
            return "<error reading payload: " + e.getMessage() + ">";
        }
    }
}