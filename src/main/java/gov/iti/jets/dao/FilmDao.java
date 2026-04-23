package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.*;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class FilmDao {

    public Film save(Dtos.FilmDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Film entity = toEntity(dto);
            entity.setId(null);
            entity.setLanguage(findRequiredLanguage(em, dto.getLanguageId()));
            entity.setOriginalLanguage(findOptionalLanguage(em, dto.getOriginalLanguageId()));

            FilmText filmText = new FilmText();
            filmText.setTitle(entity.getTitle());
            filmText.setDescription(entity.getDescription());
            filmText.setFilm(entity);
            entity.setFilmText(filmText);

            em.persist(entity);
            return entity;
        });
    }

    public Film update(Dtos.FilmDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Film entity = toEntity(dto);
            entity.setLanguage(findRequiredLanguage(em, dto.getLanguageId()));
            entity.setOriginalLanguage(findOptionalLanguage(em, dto.getOriginalLanguageId()));

            FilmText filmText = em.find(FilmText.class, dto.getId());
            if (filmText != null) {
                filmText.setTitle(dto.getTitle());
                filmText.setDescription(dto.getDescription());
                entity.setFilmText(filmText);
            }

            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Film entity = em.find(Film.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Film> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Film.class, id))
        );
    }

    public List<Film> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Film e", Film.class)
                        .getResultList()
        );
    }

    private Film toEntity(Dtos.FilmDto dto) {
        Film entity = new Film();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setReleaseYear(dto.getReleaseYear());
        entity.setRentalDuration(dto.getRentalDuration());
        entity.setRentalRate(dto.getRentalRate());
        entity.setLength(dto.getLength());
        entity.setReplacementCost(dto.getReplacementCost());
        entity.setRating(dto.getRating());
        entity.setSpecialFeatures(dto.getSpecialFeatures());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Language findRequiredLanguage(EntityManager em, Integer id) {
        Language language = em.find(Language.class, id);
        if (language == null) {
            throw new BadRequestException("Language with id " + id + " not found");
        }
        return language;
    }

    private Language findOptionalLanguage(EntityManager em, Integer id) {
        if (id == null) {
            return null;
        }
        Language language = em.find(Language.class, id);
        if (language == null) {
            throw new BadRequestException("Original language with id " + id + " not found");
        }
        return language;
    }
    public List<Actor> findActors(Integer filmId) {
        String query = "select a from Actor a join FilmActor fa where fa.film.id = :filmId and fa.actor.id = a.id";
        return JpaUtil.execute(em ->
                em.createQuery(query, Actor.class)
                        .setParameter("filmId", filmId)
                        .getResultList()
        );
    }
    public List<Store> findStores(Integer filmId) {
        String query = "from Store s join Inventory i where i.film.id = :filmId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Store.class)
                        .setParameter("filmId", filmId)
                        .getResultList()
        );
    }
    public Language getLanguage(Integer filmId) {
        String query = "from Film f join Language l where f.id = :filmId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Language.class)
                        .setParameter("filmId", filmId)
                        .getSingleResult()
        );
    }


}
