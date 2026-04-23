package gov.iti.jets.service;

import gov.iti.jets.dao.StaffDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class StaffService implements CrudService<Dtos.StaffDto, Integer> {

    private final StaffDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final StaffService instance = new StaffService();

    public StaffService() {
        this.dao = new StaffDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.StaffDto create(Dtos.StaffDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.StaffDto update(Dtos.StaffDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.StaffDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.StaffDto> findAll() {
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
    public List<Dtos.StaffDto> getStaffByName(String name) {
        return dao.findByName(name).stream().map(mapper::toDto).toList();
    }
    public Dtos.AddressDto getStaffAddress(int id) {
        return mapper.toDto(dao.getAddressByStaffId(id));
    }
    public long getActiveStaffCount() {
        return dao.getActiveStaffCount();
    }
    public long getInactiveStaffCount() {
        return dao.getInactiveStaffCount();
    }


}
