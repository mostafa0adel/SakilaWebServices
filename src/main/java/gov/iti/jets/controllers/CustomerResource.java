package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CustomerService;
import jakarta.ws.rs.Path;

@Path("/customers")
public class CustomerResource extends AbstractCrudResource<Dtos.CustomerDto> {

    public CustomerResource() {
        super(new CustomerService());
    }
}
