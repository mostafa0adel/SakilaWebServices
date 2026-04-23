package gov.iti.jets.service;

import gov.iti.jets.dao.StoreDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class StoreService implements CrudService<Dtos.StoreDto, Integer> {

    private final StoreDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final StoreService instance = new StoreService();
    public StoreService() {
        this.dao = new StoreDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.StoreDto create(Dtos.StoreDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.StoreDto update(Dtos.StoreDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.StoreDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.StoreDto> findAll() {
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
