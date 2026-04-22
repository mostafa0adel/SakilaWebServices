package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CountryService;
import jakarta.ws.rs.Path;

@Path("/countries")
public class CountryResource extends AbstractCrudResource<Dtos.CountryDto> {

    public CountryResource() {
        super(new CountryService());
    }
}
