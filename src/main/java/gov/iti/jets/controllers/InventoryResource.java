package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.InventoryService;
import jakarta.ws.rs.Path;

@Path("/inventories")
public class InventoryResource extends AbstractCrudResource<Dtos.InventoryDto> {

    public InventoryResource() {
        super(new InventoryService());
    }
}
