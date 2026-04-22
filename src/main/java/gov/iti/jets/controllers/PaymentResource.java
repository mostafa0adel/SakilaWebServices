package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.PaymentService;
import jakarta.ws.rs.Path;

@Path("/payments")
public class PaymentResource extends AbstractCrudResource<Dtos.PaymentDto> {

    public PaymentResource() {
        super(new PaymentService());
    }
}
