package gov.iti.jets.service;

import gov.iti.jets.dao.CustomerDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;

import java.util.List;
import java.util.Optional;

public class CustomerService implements CrudService<Dtos.CustomerDto, Integer> {

    private final CustomerDao dao;
    private final EntityMapper mapper;

    public CustomerService() {
        this.dao = new CustomerDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.CustomerDto create(Dtos.CustomerDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.CustomerDto update(Integer id, Dtos.CustomerDto dto) {
        dto.setId(id);
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.CustomerDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.CustomerDto> findAll() {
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
