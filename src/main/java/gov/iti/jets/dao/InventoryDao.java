package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Film;
import gov.iti.jets.model.Inventory;
import gov.iti.jets.model.Store;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class InventoryDao {

    public Inventory save(Dtos.InventoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Inventory entity = toEntity(dto);
            entity.setId(null);
            entity.setFilm(findFilm(em, dto.getFilmId()));
            entity.setStore(findStore(em, dto.getStoreId()));
            em.persist(entity);
            return entity;
        });
    }

    public Inventory update(Dtos.InventoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Inventory entity = toEntity(dto);
            entity.setFilm(findFilm(em, dto.getFilmId()));
            entity.setStore(findStore(em, dto.getStoreId()));
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Inventory entity = em.find(Inventory.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Inventory> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Inventory.class, id))
        );
    }

    public List<Inventory> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Inventory e", Inventory.class)
                        .getResultList()
        );
    }

    private Inventory toEntity(Dtos.InventoryDto dto) {
        Inventory entity = new Inventory();
        entity.setId(dto.getId());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Film findFilm(EntityManager em, Integer id) {
        Film film = em.find(Film.class, id);
        if (film == null) {
            throw new BadRequestException("Film with id " + id + " not found");
        }
        return film;
    }

    private Store findStore(EntityManager em, Integer id) {
        Store store = em.find(Store.class, id);
        if (store == null) {
            throw new BadRequestException("Store with id " + id + " not found");
        }
        return store;
    }
}
