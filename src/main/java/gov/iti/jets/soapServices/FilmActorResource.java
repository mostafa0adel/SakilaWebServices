package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.FilmActorId;
import gov.iti.jets.service.FilmActorService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "FilmActorService", portName = "FilmActorPort")
public class FilmActorResource {

    private final FilmActorService service = new FilmActorService();

    @WebResult(name = "filmActor")
    public Dtos.FilmActorDto addFilmActor(@WebParam(name = "filmActor") Dtos.FilmActorDto dto) {
        return service.create(dto);
    }
}
