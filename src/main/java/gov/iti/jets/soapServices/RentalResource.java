package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.RentalService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "RentalService", portName = "RentalPort")
public class RentalResource extends AbstractCrudSoapService<Dtos.RentalDto> {


    public RentalResource() {
        super(RentalService.getInstance());
    }

    @WebResult(name = "rentals")
    public List<Dtos.RentalDto> getAllRentals() {
        return findAllInternal();
    }

    @WebResult(name = "rental")
    public Dtos.RentalDto getRentalById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "rental")
    public Dtos.RentalDto addRental(@WebParam(name = "rental") Dtos.RentalDto rentalDto) {
        return createInternal(rentalDto);
    }

    @WebResult(name = "rental")
    public Dtos.RentalDto updateRental(@WebParam(name = "id") int id,
                                       @WebParam(name = "rental") Dtos.RentalDto rentalDto) {
        try {
            return updateInternal(rentalDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteRental(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
