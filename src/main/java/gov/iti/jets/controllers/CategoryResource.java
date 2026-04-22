package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CategoryService;
import jakarta.ws.rs.Path;

@Path("/categories")
public class CategoryResource extends AbstractCrudResource<Dtos.CategoryDto> {

    public CategoryResource() {
        super(new CategoryService());
    }
}
