package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.exception.NotFoundException;
import gov.iti.jets.service.AddressService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "AddressService", portName = "AddressPort")
public class AddressResource extends AbstractCrudSoapService<Dtos.AddressDto> {

    public AddressResource() {
        super(AddressService.getInstance());
    }

    @WebResult(name = "addresses")
    public List<Dtos.AddressDto> getAllAddresses() {
        return findAllInternal();
    }

    @WebResult(name = "address")
    public Dtos.AddressDto getAddressById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "address")
    public Dtos.AddressDto addAddress(@WebParam(name = "address") Dtos.AddressDto addressDto) {
        return createInternal(addressDto);
    }

    @WebResult(name = "address")
    public Dtos.AddressDto updateAddress(@WebParam(name = "address") Dtos.AddressDto addressDto) {
        try {
            return updateInternal(addressDto);
        } catch (NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "deleted")
    public boolean deleteAddress(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
    @WebResult(name="Stores")
    public List<Dtos.StoreDto> getStoreByAddressId(@WebParam(name = "id") int id) throws NotFoundException {
        List<Dtos.StoreDto> stores = AddressService.getInstance().getStoreByAddressId(id);
        if(stores.isEmpty()) {
            throw new NotFoundException("No stores found for address id: " + id);
        }
        return stores;
    }

    @WebResult(name="Staff")
    public List<Dtos.StaffDto> getStaffByAddressId(@WebParam(name = "id") int id) throws NotFoundException {
        List<Dtos.StaffDto> staff = AddressService.getInstance().getStaffByAddressId(id);
        if(staff.isEmpty()) {
            throw new NotFoundException("No staff found for address id: " + id);
        }

        return staff;}


    @WebResult(name="Customers")
    public List<Dtos.CustomerDto> getCustomerByAddress(@WebParam(name = "id") int id) throws   NotFoundException {
        List<Dtos.CustomerDto> customers = AddressService.getInstance().getCustomerByAddressId(id);
        if(customers.isEmpty()) {
            throw new NotFoundException("No customers found for address id: " + id);
        }
        return customers;}
}
