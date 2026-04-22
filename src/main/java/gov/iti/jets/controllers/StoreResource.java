package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.StoreService;
import jakarta.ws.rs.Path;

@Path("/stores")
public class StoreResource extends AbstractCrudResource<Dtos.StoreDto> {

    public StoreResource() {
        super(new StoreService());
    }
}
