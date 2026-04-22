package gov.iti.jets.dao;

import gov.iti.jets.model.FilmText;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class FilmTextDao {

    public FilmText save(FilmText entity) {
        return JpaUtil.executeInTransaction(em -> {
            em.persist(entity);
            return entity;
        });
    }

    public FilmText update(FilmText entity) {
        return JpaUtil.executeInTransaction(em ->
                em.merge(entity)
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            FilmText entity = em.find(FilmText.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<FilmText> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(FilmText.class, id))
        );
    }

    public List<FilmText> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from FilmText e", FilmText.class)
                        .getResultList()
        );
    }
}