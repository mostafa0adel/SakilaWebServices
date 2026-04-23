package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Country;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class CountryDao {

    public Country save(Dtos.CountryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Country entity = toEntity(dto);
            entity.setId(null);
            em.persist(entity);
            return entity;
        });
    }

    public Country update(Dtos.CountryDto dto) {
        return JpaUtil.executeInTransaction(em ->
                em.merge(toEntity(dto))
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Country entity = em.find(Country.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Country> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Country.class, id))
        );
    }

    public List<Country> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Country e", Country.class)
                        .getResultList()
        );
    }

    public List<Country> findByName(String name) {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Country e where lower(e.name) = lower(:name)", Country.class)
                        .setParameter("name", name)
                        .getResultList()
        );
    }

    private Country toEntity(Dtos.CountryDto dto) {
        Country entity = new Country();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}
