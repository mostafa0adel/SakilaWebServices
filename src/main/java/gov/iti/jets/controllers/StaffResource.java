package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.StaffService;
import jakarta.ws.rs.Path;

@Path("/staff")
public class StaffResource extends AbstractCrudResource<Dtos.StaffDto> {

    public StaffResource() {
        super(new StaffService());
    }
}
