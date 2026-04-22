package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.ActorService;
import jakarta.ws.rs.Path;

@Path("/actors")
public class ActorResource extends AbstractCrudResource<Dtos.ActorDto> {

    public ActorResource() {
        super(new ActorService());
    }
}
