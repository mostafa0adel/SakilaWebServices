package gov.iti.jets.service;

import gov.iti.jets.dao.RentalDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class RentalService implements CrudService<Dtos.RentalDto, Integer> {

    private final RentalDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final RentalService instance = new RentalService();

    public RentalService() {
        this.dao = new RentalDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.RentalDto create(Dtos.RentalDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.RentalDto update(Dtos.RentalDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.RentalDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.RentalDto> findAll() {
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
