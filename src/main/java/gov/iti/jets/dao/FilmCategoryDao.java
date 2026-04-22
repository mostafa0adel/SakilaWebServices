package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Category;
import gov.iti.jets.model.Film;
import gov.iti.jets.model.FilmCategory;
import gov.iti.jets.model.FilmCategoryId;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class FilmCategoryDao {

    public FilmCategory save(Dtos.FilmCategoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            FilmCategory entity = toEntity(dto);
            entity.setFilm(findFilm(em, dto.getFilmId()));
            entity.setCategory(findCategory(em, dto.getCategoryId()));
            em.persist(entity);
            return entity;
        });
    }

    public FilmCategory update(Dtos.FilmCategoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            FilmCategory entity = toEntity(dto);
            entity.setFilm(findFilm(em, dto.getFilmId()));
            entity.setCategory(findCategory(em, dto.getCategoryId()));
            return em.merge(entity);
        });
    }

    public void deleteById(FilmCategoryId id) {
        JpaUtil.executeInTransaction(em -> {
            FilmCategory entity = em.find(FilmCategory.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<FilmCategory> findById(FilmCategoryId id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(FilmCategory.class, id))
        );
    }

    public List<FilmCategory> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from FilmCategory e", FilmCategory.class)
                        .getResultList()
        );
    }

    private FilmCategory toEntity(Dtos.FilmCategoryDto dto) {
        FilmCategory entity = new FilmCategory();
        entity.setId(new FilmCategoryId(dto.getFilmId(), dto.getCategoryId()));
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

    private Category findCategory(EntityManager em, Integer id) {
        Category category = em.find(Category.class, id);
        if (category == null) {
            throw new BadRequestException("Category with id " + id + " not found");
        }
        return category;
    }
}
