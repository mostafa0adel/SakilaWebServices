package gov.iti.jets.service;

import gov.iti.jets.dao.FilmActorDao;
import gov.iti.jets.dto.Dtos;
import gov.iti.jets.mapper.EntityMapper;
import gov.iti.jets.model.FilmActorId;

import java.util.List;
import java.util.Optional;

public class FilmActorService implements CrudService<Dtos.FilmActorDto, FilmActorId> {

    private final FilmActorDao dao;
    private final EntityMapper mapper;

    public FilmActorService() {
        this.dao = new FilmActorDao();
        this.mapper = new EntityMapper();
    }

    @Override
    public Dtos.FilmActorDto create(Dtos.FilmActorDto dto) {
        return mapper.toDto(dao.save(dto));
    }

    @Override
    public Dtos.FilmActorDto update(Dtos.FilmActorDto dto) {
//        if (dto.getFilmId() == null || dao.findById(dto.getFilmId()).isEmpty() ) {
//            return null;
//        }
        return mapper.toDto(dao.update(dto));
    }

    @Override
    public Optional<Dtos.FilmActorDto> findById(FilmActorId id) {
        return dao.findById(id).map(mapper::toDto);
    }

    @Override
    public List<Dtos.FilmActorDto> findAll() {
        return dao.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public boolean deleteById(FilmActorId id) {
        if (dao.findById(id).isEmpty()) {
            return false;
        }
        dao.deleteById(id);
        return true;
    }
}
