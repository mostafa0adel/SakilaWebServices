package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Actor;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class ActorDao {

    public Actor save(Dtos.ActorDto actorDto) {
        return JpaUtil.executeInTransaction(em -> {
            Actor entity = toEntity(actorDto);
            entity.setId(null);
            em.persist(entity);
            return entity;
        });
    }

    public Actor update(Dtos.ActorDto actorDto) {
        return JpaUtil.executeInTransaction(em ->
                em.merge(toEntity(actorDto))
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Actor entity = em.find(Actor.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Actor> findById(Integer id) {
        System.out.println("Finding Actor with ID: " + id);
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Actor.class, id))
        );
    }
    public  Optional<Actor> findByName(String name) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.createQuery("select e from Actor e where e.firstName = :name or e.lastName = :name", Actor.class)
                        .setParameter("name", name)
                        .getSingleResult())
        );
    }

    public List<Actor> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Actor e", Actor.class)
                        .getResultList()
        );
    }
    private Actor toEntity(Dtos.ActorDto dto) {
        Actor entity = new Actor();
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}