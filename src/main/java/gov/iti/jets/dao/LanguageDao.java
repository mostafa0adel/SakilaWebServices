package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Language;
import gov.iti.jets.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class LanguageDao {

    public Language save(Dtos.LanguageDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Language entity = toEntity(dto);
            entity.setId(null);
            em.persist(entity);
            return entity;
        });
    }

    public Language update(Dtos.LanguageDto dto) {
        return JpaUtil.executeInTransaction(em ->
                em.merge(toEntity(dto))
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Language entity = em.find(Language.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Language> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Language.class, id))
        );
    }

    public List<Language> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Language e", Language.class)
                        .getResultList()
        );
    }

    private Language toEntity(Dtos.LanguageDto dto) {
        Language entity = new Language();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }
}
