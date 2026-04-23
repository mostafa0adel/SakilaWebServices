package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Language;
import gov.iti.jets.service.FilmService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "FilmService", portName = "FilmPort")
public class FilmResource extends AbstractCrudSoapService<Dtos.FilmDto> {

    public FilmResource() {
        super(FilmService.getInstance());
    }

    @WebResult(name = "films")
    public List<Dtos.FilmDto> getAllFilms() {
        return findAllInternal();
    }

    @WebResult(name = "film")
    public Dtos.FilmDto getFilmById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "film")
    public Dtos.FilmDto addFilm(@WebParam(name = "film") Dtos.FilmDto filmDto) {
        return createInternal(filmDto);
    }

    @WebResult(name = "film")
    public Dtos.FilmDto updateFilm(@WebParam(name = "film") Dtos.FilmDto filmDto) {
        try {
            return updateInternal(filmDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteFilm(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }

    @WebResult(name="Actors")
    public List<Dtos.ActorDto> getFilmActorsById(@WebParam(name = "id") int id) {
        return FilmService.getInstance().getActorsByFilmId(id);
    }


    @WebResult(name="Stores")
    public List<Dtos.StoreDto> getFilmStores(@WebParam(name = "id") int id) {
        return FilmService.getInstance().getStoresByFilmId(id);
    }

    @WebResult(name="Language")
    public Dtos.LanguageDto getFilmLanguageById(@WebParam(name = "id") int id) {
        return   FilmService.getInstance().getLanguageByFilmId(id);
    }



}
