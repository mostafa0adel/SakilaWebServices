package gov.iti.jets.exception;

import jakarta.xml.ws.WebFault;


@WebFault(name = "NotFound", targetNamespace = "http://www.iti.gov.eg/jets/exception")
public class NotFoundException extends Exception {

    private final String faultInfo;

    public NotFoundException(String message) {
        super(message);
        this.faultInfo = message;
    }

    public NotFoundException(String message, String faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    /** Required by JAX-WS to populate the fault detail element. */
    public String getFaultInfo() {
        return faultInfo;
    }
}
