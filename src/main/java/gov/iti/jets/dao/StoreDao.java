package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Address;
import gov.iti.jets.model.Staff;
import gov.iti.jets.model.Store;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class StoreDao {

    public Store save(Dtos.StoreDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Store entity = toEntity(dto);
            entity.setId(null);
            entity.setManagerStaff(findManagerStaff(em, dto.getManagerStaffId()));
            entity.setAddress(findAddress(em, dto.getAddressId()));
            em.persist(entity);
            return entity;
        });
    }

    public Store update(Dtos.StoreDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Store entity = toEntity(dto);
            entity.setManagerStaff(findManagerStaff(em, dto.getManagerStaffId()));
            entity.setAddress(findAddress(em, dto.getAddressId()));
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Store entity = em.find(Store.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Store> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Store.class, id))
        );
    }

    public List<Store> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Store e", Store.class)
                        .getResultList()
        );
    }

    private Store toEntity(Dtos.StoreDto dto) {
        Store entity = new Store();
        entity.setId(dto.getId());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Staff findManagerStaff(EntityManager em, Integer id) {
        Staff staff = em.find(Staff.class, id);
        if (staff == null) {
            throw new BadRequestException("Staff with id " + id + " not found");
        }
        return staff;
    }

    private Address findAddress(EntityManager em, Integer id) {
        Address address = em.find(Address.class, id);
        if (address == null) {
            throw new BadRequestException("Address with id " + id + " not found");
        }
        return address;
    }
}
