package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CityService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "CityService", portName = "CityPort")
public class CityResource extends AbstractCrudSoapService<Dtos.CityDto> {

    public CityResource() {
        super(CityService.getInstance());
    }

    @WebResult(name = "cities")
    public List<Dtos.CityDto> getAllCities() {
        return findAllInternal();
    }

    @WebResult(name = "city")
    public Dtos.CityDto getCityById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "cities")
    public List<Dtos.CityDto> getCityByName(@WebParam(name = "name") String name) {
        return CityService.getInstance().findByName(name);
    }

    @WebResult(name = "city")
    public Dtos.CityDto addCity(@WebParam(name = "city") Dtos.CityDto cityDto) {
        return createInternal(cityDto);
    }

    @WebResult(name = "city")
    public Dtos.CityDto updateCity(@WebParam(name = "city") Dtos.CityDto cityDto) {
        try {
            return updateInternal(cityDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteCity(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
