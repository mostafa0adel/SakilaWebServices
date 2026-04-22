package gov.iti.jets.service;

import gov.iti.jets.dao.FilmDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;

import java.util.List;
import java.util.Optional;

public class FilmService implements CrudService<Dtos.FilmDto, Integer> {

    private final FilmDao dao;
    private final EntityMapper mapper;

    public FilmService() {
        this.dao = new FilmDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.FilmDto create(Dtos.FilmDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.FilmDto update(Integer id, Dtos.FilmDto dto) {
        dto.setId(id);
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.FilmDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.FilmDto> findAll() {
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
