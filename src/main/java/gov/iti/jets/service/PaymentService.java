package gov.iti.jets.service;

import gov.iti.jets.dao.PaymentDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class PaymentService implements CrudService<Dtos.PaymentDto, Integer> {

    private final PaymentDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final PaymentService instance = new PaymentService();

    public PaymentService() {
        this.dao = new PaymentDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.PaymentDto create(Dtos.PaymentDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.PaymentDto update(Dtos.PaymentDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.PaymentDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.PaymentDto> findAll() {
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
