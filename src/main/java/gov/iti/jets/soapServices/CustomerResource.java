package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.exception.NotFoundException;
import gov.iti.jets.service.CustomerService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "CustomerService", portName = "CustomerPort")
public class CustomerResource extends AbstractCrudSoapService<Dtos.CustomerDto> {

    public CustomerResource() {
        super(CustomerService.getInstance());
    }

    @WebResult(name = "customers")
    public List<Dtos.CustomerDto> getAllCustomers() {
        return findAllInternal();
    }

    @WebResult(name = "customer")
    public Dtos.CustomerDto getCustomerById(@WebParam(name = "id") int id) throws NotFoundException {
        return findByIdInternal(id);
    }

    @WebResult(name = "customer")
    public Dtos.CustomerDto addCustomer(@WebParam(name = "customer") Dtos.CustomerDto customerDto) {
        return createInternal(customerDto);
    }

    @WebResult(name = "customer")
    public Dtos.CustomerDto updateCustomer(
                                           @WebParam(name = "customer") Dtos.CustomerDto customerDto) throws NotFoundException {
        return updateInternal(customerDto);
    }
    @WebResult(name = "deleted")
    public boolean deleteCustomer(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
    @WebResult(name="Address")
    public Dtos.AddressDto getCustomerAddress(@WebParam(name="id") int id) {
        return CustomerService.getInstance().getAddressByCustomerId(id);
    }

    @WebResult(name="Store")
    public Dtos.StoreDto getCustomerStore(@WebParam(name="id") int id) {
        return CustomerService.getInstance().getStoreByCustomerId(id);
    }

    @WebResult(name="Payments")
    public List<Dtos.PaymentDto> getCustomerPayments(@WebParam(name="id") int id) {
        return CustomerService.getInstance().getPaymentsByCustomerId(id);
    }

    @WebResult(name="Rentals")
    public List<Dtos.RentalDto> getCustomerRents(@WebParam(name="id") int id) {
        return CustomerService.getInstance().getRentalsByCustomerId(id);
    }
}
