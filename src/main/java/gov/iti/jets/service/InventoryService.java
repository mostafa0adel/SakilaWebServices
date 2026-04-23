package gov.iti.jets.service;

import gov.iti.jets.dao.InventoryDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class InventoryService implements CrudService<Dtos.InventoryDto, Integer> {

    private final InventoryDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final InventoryService instance = new InventoryService();

    public InventoryService() {
        this.dao = new InventoryDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.InventoryDto create(Dtos.InventoryDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.InventoryDto update(Dtos.InventoryDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.InventoryDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.InventoryDto> findAll() {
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
