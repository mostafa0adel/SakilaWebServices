package gov.iti.jets.service;

import gov.iti.jets.dao.AddressDao;
import gov.iti.jets.dao.CityDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import gov.iti.jets.model.Address;
import gov.iti.jets.model.City;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;

import java.util.List;
import java.util.Optional;

public class AddressService implements CrudService<Dtos.AddressDto, Integer> {

    private final AddressDao dao;
    private final EntityMapper mapper;

    public AddressService() {
        this.dao = new AddressDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.AddressDto create(Dtos.AddressDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.AddressDto update(Integer id, Dtos.AddressDto dto) {
        dto.setId(id);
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


}
