package gov.iti.jets.service;

import gov.iti.jets.dao.CityDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class CityService implements CrudService<Dtos.CityDto, Integer> {

    private final CityDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final CityService instance = new CityService();

    public CityService() {
        this.dao = new CityDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.CityDto create(Dtos.CityDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.CityDto update(Dtos.CityDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.CityDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.CityDto> findAll() {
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

    public List<Dtos.CityDto> findByName(String name) {
        return dao.findByName(name).stream().map(mapper::toDto).toList();
    }
}
