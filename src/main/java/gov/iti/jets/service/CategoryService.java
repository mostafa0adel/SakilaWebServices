package gov.iti.jets.service;

import gov.iti.jets.dao.CategoryDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import gov.iti.jets.model.Category;

import java.util.List;
import java.util.Optional;

public class CategoryService implements CrudService<Dtos.CategoryDto, Integer> {

    private final CategoryDao dao;
    private final EntityMapper mapper;

    public CategoryService() {
        this.dao = new CategoryDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.CategoryDto create(Dtos.CategoryDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.CategoryDto update(Integer id, Dtos.CategoryDto dto) {
        dto.setId(id);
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


}
