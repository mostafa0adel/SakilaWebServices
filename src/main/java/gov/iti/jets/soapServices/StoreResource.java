package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.StoreService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "StoreService", portName = "StorePort")
public class StoreResource extends AbstractCrudSoapService<Dtos.StoreDto> {

    public StoreResource() {
        super(StoreService.getInstance());
    }

    @WebResult(name = "stores")
    public List<Dtos.StoreDto> getAllStores() {
        return findAllInternal();
    }

    @WebResult(name = "store")
    public Dtos.StoreDto getStoreById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "store")
    public Dtos.StoreDto addStore(@WebParam(name = "store") Dtos.StoreDto storeDto) {
        return createInternal(storeDto);
    }

    @WebResult(name = "store")
    public Dtos.StoreDto updateStore(@WebParam(name = "id") int id,
                                     @WebParam(name = "store") Dtos.StoreDto storeDto) {
        try {
            return updateInternal(storeDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteStore(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
