package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CountryService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "CountryService", portName = "CountryPort")
public class CountryResource extends AbstractCrudSoapService<Dtos.CountryDto> {

    public CountryResource() {
        super(CountryService.getInstance());
    }

    @WebResult(name = "countries")
    public List<Dtos.CountryDto> getAllCountries() {
        return findAllInternal();
    }

    @WebResult(name = "country")
    public Dtos.CountryDto getCountryById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "countries")
    public List<Dtos.CountryDto> getCountryByName(@WebParam(name = "name") String name) {
        return CountryService.getInstance().findByName(name);
    }

    @WebResult(name = "country")
    public Dtos.CountryDto addCountry(@WebParam(name = "country") Dtos.CountryDto countryDto) {
        return createInternal(countryDto);
    }

    @WebResult(name = "country")
    public Dtos.CountryDto updateCountry(
                                         @WebParam(name = "country") Dtos.CountryDto countryDto) {
        try {
            return updateInternal(countryDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteCountry(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
