package gov.iti.jets.service;

import gov.iti.jets.dao.FilmCategoryDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import gov.iti.jets.model.FilmCategoryId;

import java.util.List;
import java.util.Optional;

public class FilmCategoryService implements CrudService<Dtos.FilmCategoryDto, FilmCategoryId> {

    private final FilmCategoryDao dao;
    private final EntityMapper mapper;

    public FilmCategoryService() {
        this.dao = new FilmCategoryDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.FilmCategoryDto create(Dtos.FilmCategoryDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.FilmCategoryDto update(FilmCategoryId id, Dtos.FilmCategoryDto dto) {
        dto.setFilmId(id.getFilmId());
        dto.setCategoryId(id.getCategoryId());
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.FilmCategoryDto> findById(FilmCategoryId id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.FilmCategoryDto> findAll() {
        return dao.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public boolean deleteById(FilmCategoryId id) {
        if (dao.findById(id).isEmpty()) {
            return false;
        }
        dao.deleteById(id);
        return true;
    }
}
