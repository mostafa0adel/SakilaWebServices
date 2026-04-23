package gov.iti.jets.service;

import gov.iti.jets.dao.CategoryDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class CategoryService implements CrudService<Dtos.CategoryDto, Integer> {

    private final CategoryDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final CategoryService instance = new CategoryService();

    public CategoryService() {
        this.dao = new CategoryDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.CategoryDto create(Dtos.CategoryDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.CategoryDto update(Dtos.CategoryDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.CategoryDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.CategoryDto> findAll() {
        return dao.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public boolean deleteById(Integer id) {
        if (dao.findById(id).isEmpty()) {
            return false;
        }
        dao.deleteById(id);
        return true;
    }
    public List<Dtos.CategoryDto> searchByName(String name) {
        return dao.searchByName(name).stream().map(mapper::toDto).toList();
    }
    public List<Dtos.FilmDto> getFilmsByCategoryId(Integer categoryId) {
        return dao.getFilmsByCategoryId(categoryId).stream().map(mapper::toDto).toList();
    }


}
