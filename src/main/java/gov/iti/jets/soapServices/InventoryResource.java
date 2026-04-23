package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.InventoryService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "InventoryService", portName = "InventoryPort")
public class InventoryResource extends AbstractCrudSoapService<Dtos.InventoryDto> {

    public InventoryResource() {
        super(InventoryService.getInstance());
    }

    @WebResult(name = "inventories")
    public List<Dtos.InventoryDto> getAllInventories() {
        return findAllInternal();
    }

    @WebResult(name = "inventory")
    public Dtos.InventoryDto getInventoryById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "inventory")
    public Dtos.InventoryDto addInventory(@WebParam(name = "inventory") Dtos.InventoryDto inventoryDto) {
        return createInternal(inventoryDto);
    }

    @WebResult(name = "inventory")
    public Dtos.InventoryDto updateInventory(
                                             @WebParam(name = "inventory") Dtos.InventoryDto inventoryDto) {
        try {
            return updateInternal(inventoryDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteInventory(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
