//package gov.iti.jets.handler;
//
//import gov.iti.jets.model.WebUser;
//import gov.iti.jets.util.JpaUtil;
//import jakarta.persistence.EntityManager;
//import jakarta.xml.soap.*;
//import jakarta.xml.ws.handler.MessageContext;
//import jakarta.xml.ws.handler.soap.SOAPHandler;
//import jakarta.xml.ws.handler.soap.SOAPMessageContext;
//import jakarta.xml.ws.soap.SOAPFaultException;
//import org.w3c.dom.NodeList;
//
//import javax.xml.namespace.QName;
//import java.io.ByteArrayOutputStream;
//import java.nio.charset.StandardCharsets;
//import java.util.Iterator;
//import java.util.Set;
//
//public class WSSecurityHandler implements SOAPHandler<SOAPMessageContext> {
//    private static final String WSSE_PREFIX = "wsse";
//    private static final String WSSE_URI = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd";
//    @Override
//    public boolean handleMessage(SOAPMessageContext context) {
//        // We only want to check INBOUND messages (Requests coming TO the server)
//        Boolean isOutbound = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);
//
//        if (!isOutbound) {
//            try {
//                SOAPMessage soapMessage = context.getMessage();
//                SOAPEnvelope envelope = soapMessage.getSOAPPart().getEnvelope();
//                SOAPHeader header = envelope.getHeader();
//                SOAPBody body = envelope.getBody();
//                NodeList nationalId = body.getElementsByTagName("NationalId");
//
//                if (header == null) {
//                    generateSOAPErrMessage(soapMessage, "Missing SOAP Header.");
//                }
//                QName operation = (QName) context.get(MessageContext.WSDL_OPERATION);
//                String opName = operation != null ? operation.getLocalPart() : "";
//
//                if ("registerCustomer".equals(opName)) {
//                    return true;
//                }
//
//                // 2. Find the <wsse:Security> block
//                Iterator<?> headerElements = header.getChildElements();
//                boolean securityFound = false;
//                String username = null;
//                String password = null;
//
//                while (headerElements.hasNext()) {
//                    SOAPElement element = (SOAPElement) headerElements.next();
//                    if (element.getLocalName().equals("Security") && element.getNamespaceURI().equals(WSSE_URI)) {
//                        securityFound = true;
//
//                        // 3. Extract Username and Password
//                        NodeList usernameTokens = element.getElementsByTagNameNS(WSSE_URI, "UsernameToken");
//                        if (usernameTokens.getLength() > 0) {
//                            SOAPElement usernameToken = (SOAPElement) usernameTokens.item(0);
//
//                            NodeList usernames = usernameToken.getElementsByTagNameNS(WSSE_URI, "Username");
//                            NodeList passwords = usernameToken.getElementsByTagNameNS(WSSE_URI, "Password");
//
//                            if (usernames.getLength() > 0) username = usernames.item(0).getTextContent();
//                            if (passwords.getLength() > 0) password = passwords.item(0).getTextContent();
//                        }
//                        break;
//                    }
//                }
//
//                if (!securityFound) {
//                    generateSOAPErrMessage(soapMessage, "Missing WS-Security Header.");
//                }
//                EntityManager em = JpaUtil.getEntityManager();
//                WebUser user = em.find(WebUser.class, username);
//                em.close();
//                if (user == null) {
//                    generateSOAPErrMessage(soapMessage, "userName not found." + username);
//                }
//                assert user != null;
//                if (user.getPassword().equals(password)) {
//                    if (nationalId.getLength() > 0) {
//                        String nid = nationalId.item(0).getTextContent();
//                        if(!user.getCustomerProfile().getNationalId().equals(nid)){
//                            generateSOAPErrMessage(soapMessage, "National ID does not match the authenticated user.");
//                        }
//                    }
//                    return true;
//                } else {
//                    // Invalid credentials
//                    generateSOAPErrMessage(soapMessage, "Invalid Username or Password.");
//                }
//
//            } catch (SOAPException e) {
//                System.err.println("Error reading SOAP header: " + e.getMessage());
//                return false;
//            }
//        }
//
//        return true;
//    }
//
//    private void generateSOAPErrMessage(SOAPMessage msg, String reason) {
//        try {
//            SOAPBody soapBody = msg.getSOAPPart().getEnvelope().getBody();
//            SOAPFault soapFault = soapBody.addFault();
//            soapFault.setFaultString(reason);
//            throw new SOAPFaultException(soapFault);
//        } catch (SOAPException e) {
//            throw new RuntimeException("Error generating SOAP Fault", e);
//        }
//    }
//
//
//
//    @Override
//    public void close(MessageContext context) {
//        // Cleanup resources if necessary
//    }
//
//    @Override
//    public Set<QName> getHeaders() {
//        // Indicate what headers this handler understands
//        return Set.of(new QName(WSSE_URI, "Security"));
//    }
//
//
//    @Override
//    public boolean handleFault(SOAPMessageContext ctx) {
//        print("FAULT", ctx);
//        return true;
//    }
//
//
//    // ── Helpers ──────────────────────────────────────────────────────────────
//
//    private void print(String direction, SOAPMessageContext ctx) {
//        String operation = extractOperation(ctx);
//        String service   = extractService(ctx);
//        String payload   = extractPayload(ctx.getMessage());
//
//        System.out.println("=== SOAP " + direction + " [" + service + "::" + operation + "] ===");
//        System.out.println(payload);
//        System.out.println("=".repeat(60));
//    }
//
//    private String extractPayload(SOAPMessage message) {
//        try {
//            ByteArrayOutputStream baos = new ByteArrayOutputStream();
//            message.writeTo(baos);
//            return baos.toString(StandardCharsets.UTF_8);
//        } catch (Exception e) {
//            return "<error reading payload: " + e.getMessage() + ">";
//        }
//    }
//
//    private String extractOperation(SOAPMessageContext ctx) {
//        QName op = (QName) ctx.get(MessageContext.WSDL_OPERATION);
//        return op != null ? op.getLocalPart() : "unknown";
//    }
//
//    private String extractService(SOAPMessageContext ctx) {
//        QName svc = (QName) ctx.get(MessageContext.WSDL_SERVICE);
//        return svc != null ? svc.getLocalPart() : "unknown";
//    }
//}
