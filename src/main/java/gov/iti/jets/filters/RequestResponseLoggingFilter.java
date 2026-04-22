package gov.iti.jets.filters;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.logging.Logger;

@Provider
public class RequestResponseLoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger LOGGER = Logger.getLogger(RequestResponseLoggingFilter.class.getName());
    private static final String START_TIME_PROPERTY = RequestResponseLoggingFilter.class.getName() + ".startTime";

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        requestContext.setProperty(START_TIME_PROPERTY, System.nanoTime());
        LOGGER.info(() -> String.format(
                "Incoming request: %s %s",
                requestContext.getMethod(),
                requestContext.getUriInfo().getRequestUri()
        ));
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
        long durationMs = getDurationMs(requestContext);
        LOGGER.info(() -> String.format(
                "Outgoing response: %s %s -> %d (%d ms)",
                requestContext.getMethod(),
                requestContext.getUriInfo().getRequestUri(),
                responseContext.getStatus(),
                durationMs
        ));
        responseContext.getHeaders().add("X-PowerBy", "Mostafa Adel");
    }

    private long getDurationMs(ContainerRequestContext requestContext) {
        Object startTime = requestContext.getProperty(START_TIME_PROPERTY);
        if (startTime instanceof Long startedAt) {
            return (System.nanoTime() - startedAt) / 1_000_000;
        }
        return -1L;
    }
}
