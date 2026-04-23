package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Category;
import gov.iti.jets.model.Film;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class CategoryDao {

    public Category save(Dtos.CategoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Category entity = toEntity(dto);
            entity.setId(null);
            em.persist(entity);
            return entity;
        });
    }

    public Category update(Dtos.CategoryDto dto) {
        return JpaUtil.executeInTransaction(em ->
                em.merge(toEntity(dto))
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Category entity = em.find(Category.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Category> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Category.class, id))
        );
    }

    public List<Category> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Category e", Category.class)
                        .getResultList()
        );
    }
    public List<Category> searchByName(String name) {
        return JpaUtil.execute(em ->
                em.createQuery("select c from Category c where c.name like :name", Category.class)
                        .setParameter("name", "%" + name + "%")
                        .getResultList()
        );
    }
    public List<Film> getFilmsByCategoryId(Integer categoryId) {
        String query = "select f from Film f join FilmCategory fc on f.id = fc.film.id where fc.category.id = ?1";
        return JpaUtil.execute(em ->
                em.createQuery(query, Film.class)
                        .setParameter(1, categoryId)
                        .getResultList()
        );
    }
    private Category toEntity(Dtos.CategoryDto dto) {
        Category entity = new Category();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}