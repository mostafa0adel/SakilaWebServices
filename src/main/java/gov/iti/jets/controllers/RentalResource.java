package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.RentalService;
import jakarta.ws.rs.Path;

@Path("/rentals")
public class RentalResource extends AbstractCrudResource<Dtos.RentalDto> {

    public RentalResource() {
        super(new RentalService());
    }
}
