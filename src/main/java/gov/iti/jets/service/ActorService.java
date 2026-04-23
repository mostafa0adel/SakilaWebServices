package gov.iti.jets.service;

import gov.iti.jets.dao.ActorDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

public class ActorService implements CrudService<Dtos.ActorDto, Integer> {

    private final ActorDao dao;
    private final EntityMapper mapper;
    @Getter
    private static final ActorService instance = new ActorService();
    public ActorService() {
        this.dao = new ActorDao();
        this.mapper = new EntityMapper();
    }


    @Override
    public Dtos.ActorDto create(Dtos.ActorDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.ActorDto update(Dtos.ActorDto dto) {
        if (dto.getId() == null || dao.findById(dto.getId()).isEmpty() ) {
            return null;
        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.ActorDto> findById(Integer id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.ActorDto> findAll() {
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
    public List<Dtos.ActorDto> findByName(String name) {
        return dao.findByName(name).stream().map(mapper::toDto).toList();
    }


}
