package gov.iti.jets.service;

import gov.iti.jets.dao.LanguageDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class LanguageService implements CrudService<Dtos.LanguageDto, Integer> {

    private final LanguageDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final LanguageService instance = new LanguageService();

    public LanguageService() {
        this.dao = new LanguageDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.LanguageDto create(Dtos.LanguageDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.LanguageDto update(Dtos.LanguageDto dto) {
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.LanguageDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.LanguageDto> findAll() {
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
