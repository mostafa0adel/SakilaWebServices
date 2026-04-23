package gov.iti.jets.service;

import java.util.List;
import java.util.Optional;

public interface CrudService<T, ID> {

    T create(T dto);

    T update(T dto);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean deleteById(ID id);
}
