package gov.iti.jets.service;

import gov.iti.jets.dao.CountryDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class CountryService implements CrudService<Dtos.CountryDto, Integer> {

    private final CountryDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final CountryService instance = new CountryService();

    public CountryService() {
        this.dao = new CountryDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.CountryDto create(Dtos.CountryDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.CountryDto update(Dtos.CountryDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.CountryDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.CountryDto> findAll() {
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

    public List<Dtos.CountryDto> findByName(String name) {
        return dao.findByName(name).stream().map(mapper::toDto).toList();
    }
}
