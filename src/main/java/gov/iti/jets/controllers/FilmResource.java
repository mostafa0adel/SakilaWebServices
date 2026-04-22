package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.FilmService;
import jakarta.ws.rs.Path;

@Path("/films")
public class FilmResource extends AbstractCrudResource<Dtos.FilmDto> {

    public FilmResource() {
        super(new FilmService());
    }
}
