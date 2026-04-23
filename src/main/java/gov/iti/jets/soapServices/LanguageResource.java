package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.LanguageService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "LanguageService", portName = "LanguagePort")
public class LanguageResource extends AbstractCrudSoapService<Dtos.LanguageDto> {

    public LanguageResource() {
        super(LanguageService.getInstance());
    }

    @WebResult(name = "languages")
    public List<Dtos.LanguageDto> getAllLanguages() {
        return findAllInternal();
    }

    @WebResult(name = "language")
    public Dtos.LanguageDto getLanguageById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "language")
    public Dtos.LanguageDto addLanguage(@WebParam(name = "language") Dtos.LanguageDto languageDto) {
        return createInternal(languageDto);
    }

    @WebResult(name = "language")
    public Dtos.LanguageDto updateLanguage(@WebParam(name = "language") Dtos.LanguageDto languageDto) {
        try {
            return updateInternal(languageDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteLanguage(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
