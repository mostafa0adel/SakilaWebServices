package gov.iti.jets.soapServices;

import gov.iti.jets.exception.NotFoundException;
import gov.iti.jets.service.CrudService;
import jakarta.jws.HandlerChain;
import java.util.List;
@HandlerChain(file = "handlers.xml")
public abstract class AbstractCrudSoapService<D> {

    private final CrudService<D, Integer> service;

    protected AbstractCrudSoapService(CrudService<D, Integer> service) {
        this.service = service;
    }

    protected List<D> findAllInternal() {
        return service.findAll();
    }

    protected D findByIdInternal(Integer id) throws NotFoundException {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return service.findById(id).orElseThrow(() -> new NotFoundException("Entity not found"+" with id: "+id));
    }

    protected D createInternal(D dto) {
        return service.create(dto);
    }

    protected D updateInternal(D dto) throws NotFoundException {
     dto = service.update(dto);
     if (dto == null) {
         throw new NotFoundException("Entity with the given ID does not exist");
     }
     return dto;
    }
    protected boolean deleteByIdInternal(Integer id) {
        return service.deleteById(id);
    }

}
