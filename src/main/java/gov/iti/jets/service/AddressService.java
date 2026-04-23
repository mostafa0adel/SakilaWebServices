package gov.iti.jets.service;

import gov.iti.jets.dao.AddressDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class AddressService implements CrudService<Dtos.AddressDto, Integer> {

    private final AddressDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final AddressService instance = new AddressService();
    public AddressService() {
        this.dao = new AddressDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.AddressDto create(Dtos.AddressDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.AddressDto update(Dtos.AddressDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.AddressDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.AddressDto> findAll() {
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
    public List<Dtos.StoreDto> getStoreByAddressId(Integer id)
    {
        return dao.getStoreByAddress(id).stream().map(mapper::toDto).toList();
    }
    public List<Dtos.CustomerDto> getCustomerByAddressId(Integer id)
    {
        return dao.getCustomerByAddress(id).stream().map(mapper::toDto).toList();
    }
    public List<Dtos.StaffDto> getStaffByAddressId(Integer id)
    {
        return dao.getStaffByAddress(id).stream().map(mapper::toDto).toList();
    }


}
