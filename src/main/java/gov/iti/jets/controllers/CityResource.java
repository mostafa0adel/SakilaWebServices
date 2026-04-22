package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CityService;
import jakarta.ws.rs.Path;

@Path("/cities")
public class CityResource extends AbstractCrudResource<Dtos.CityDto> {

    public CityResource() {
        super(new CityService());
    }
}
