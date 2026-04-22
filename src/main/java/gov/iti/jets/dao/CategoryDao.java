package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Category;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class CategoryDao {

    public Category save(Dtos.CategoryDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Category entity = toEntity(dto);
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
    private Category toEntity(Dtos.CategoryDto dto) {
        Category entity = new Category();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}