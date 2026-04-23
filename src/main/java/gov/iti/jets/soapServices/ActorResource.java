package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.exception.NotFoundException;
import gov.iti.jets.service.ActorService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "ActorService", portName = "ActorPort")
public class ActorResource extends AbstractCrudSoapService<Dtos.ActorDto> {

    public ActorResource() {
        super(ActorService.getInstance());
    }

    @WebResult(name = "actors")
    public List<Dtos.ActorDto> getAllActors() {
        return findAllInternal();
    }

    @WebResult(name = "actor")
    public Dtos.ActorDto getActorById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "actors")
    public List<Dtos.ActorDto> getActorByName(@WebParam(name = "name") String name) throws NotFoundException {
        if (name == null || name.isEmpty()) {
            throw new NotFoundException("Name parameter cannot be null");
        }
        List<Dtos.ActorDto> actors = ActorService.getInstance().findByName(name);
        if (actors.isEmpty()) {
            throw new NotFoundException("No actors found with name: " + name);
        }
        return actors;}

    @WebResult(name = "actor")
    public Dtos.ActorDto addNewActor(@WebParam(name = "actor") Dtos.ActorDto actorDto) {
        return createInternal(actorDto);
    }

    @WebResult(name = "actor")
    public Dtos.ActorDto updateActor(@WebParam(name = "actor") Dtos.ActorDto actorDto) {
        try {
            return updateInternal(actorDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteActor(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
