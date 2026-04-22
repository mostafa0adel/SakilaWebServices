package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.LanguageService;
import jakarta.ws.rs.Path;

@Path("/languages")
public class LanguageResource extends AbstractCrudResource<Dtos.LanguageDto> {

    public LanguageResource() {
        super(new LanguageService());
    }
}
