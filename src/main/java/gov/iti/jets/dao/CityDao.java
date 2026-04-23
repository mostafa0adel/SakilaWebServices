package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.City;
import gov.iti.jets.model.Country;
import gov.iti.jets.util.JpaUtil;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class CityDao {

    public City save(Dtos.CityDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            City entity = toEntity(dto);
            entity.setId(null);
            Country country = em.find(Country.class, dto.getCountryId());
            if (country == null) {
                throw new BadRequestException("Country with id " + dto.getCountryId() + " not found");
            }
            entity.setCountry(country);
            em.persist(entity);
            return entity;
        });
    }

    public City update(Dtos.CityDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Country country = em.find(Country.class, dto.getCountryId());
            if (country == null) {
                throw new BadRequestException("Country with id " + dto.getCountryId() + " not found");
            }
            City entity = toEntity(dto);
            entity.setCountry(country);
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            City entity = em.find(City.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<City> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(City.class, id))
        );
    }

    public List<City> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from City e", City.class)
                        .getResultList()
        );
    }

    public List<City> findByName(String name) {
        return JpaUtil.execute(em ->
                em.createQuery("select e from City e where lower(e.name) = lower(:name)", City.class)
                        .setParameter("name", name)
                        .getResultList()
        );
    }

    private City toEntity(Dtos.CityDto dto) {
        City entity = new City();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}
