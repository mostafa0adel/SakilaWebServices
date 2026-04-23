package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.FilmCategoryId;
import gov.iti.jets.service.FilmCategoryService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "FilmCategoryService", portName = "FilmCategoryPort")
public class FilmCategoryResource {

    private final FilmCategoryService service = new FilmCategoryService();


    @WebResult(name = "filmCategory")
    public Dtos.FilmCategoryDto addFilmCategory(@WebParam(name = "filmCategory") Dtos.FilmCategoryDto dto) {
        return service.create(dto);
    }

}
