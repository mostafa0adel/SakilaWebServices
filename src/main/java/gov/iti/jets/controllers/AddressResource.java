package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.AddressService;
import jakarta.ws.rs.Path;

@Path("/addresses")
public class AddressResource extends AbstractCrudResource<Dtos.AddressDto> {

    public AddressResource() {
        super(new AddressService());
    }
}
