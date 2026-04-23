package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Actor;
import gov.iti.jets.model.Film;
import gov.iti.jets.model.FilmActor;
import gov.iti.jets.model.FilmActorId;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class FilmActorDao {

    public FilmActor save(Dtos.FilmActorDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            FilmActor entity = toEntity(dto);
            entity.setActor(findActor(em, dto.getActorId()));
            entity.setFilm(findFilm(em, dto.getFilmId()));
            em.persist(entity);
            return entity;
        });
    }

    public FilmActor update(Dtos.FilmActorDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            FilmActor entity = toEntity(dto);
            entity.setActor(findActor(em, dto.getActorId()));
            entity.setFilm(findFilm(em, dto.getFilmId()));
            return em.merge(entity);
        });
    }

    public void deleteById(FilmActorId id) {
        JpaUtil.executeInTransaction(em -> {
            FilmActor entity = em.find(FilmActor.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<FilmActor> findById(FilmActorId id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(FilmActor.class, id))
        );
    }

    public List<FilmActor> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from FilmActor e", FilmActor.class)
                        .getResultList()
        );
    }

    private FilmActor toEntity(Dtos.FilmActorDto dto) {
        FilmActor entity = new FilmActor();
        entity.setId(new FilmActorId(dto.getActorId(), dto.getFilmId()));
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Actor findActor(EntityManager em, Integer id) {
        Actor actor = em.find(Actor.class, id);
        if (actor == null) {
            throw new BadRequestException("ActorResource with id " + id + " not found");
        }
        return actor;
    }

    private Film findFilm(EntityManager em, Integer id) {
        Film film = em.find(Film.class, id);
        if (film == null) {
            throw new BadRequestException("Film with id " + id + " not found");
        }
        return film;
    }
}
