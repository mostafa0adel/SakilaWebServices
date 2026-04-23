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

public class StaffDao {

    public Staff save(Dtos.StaffDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Staff entity = toEntity(dto);
            entity.setId(null);
            entity.setAddress(findAddress(em, dto.getAddressId()));
            entity.setStore(findStore(em, dto.getStoreId()));
            em.persist(entity);
            return entity;
        });
    }

    public Staff update(Dtos.StaffDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Staff entity = toEntity(dto);
            entity.setAddress(findAddress(em, dto.getAddressId()));
            entity.setStore(findStore(em, dto.getStoreId()));
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Staff entity = em.find(Staff.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Staff> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Staff.class, id))
        );
    }

    public List<Staff> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Staff e", Staff.class)
                        .getResultList()
        );
    }

    private Staff toEntity(Dtos.StaffDto dto) {
        Staff entity = new Staff();
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setPicture(dto.getPicture());
        entity.setEmail(dto.getEmail());
        entity.setActive(dto.getActive());
        entity.setUsername(dto.getUsername());
        entity.setPassword(dto.getPassword());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Address findAddress(EntityManager em, Integer id) {
        Address address = em.find(Address.class, id);
        if (address == null) {
            throw new BadRequestException("Address with id " + id + " not found");
        }
        return address;
    }

    private Store findStore(EntityManager em, Integer id) {
        Store store = em.find(Store.class, id);
        if (store == null) {
            throw new BadRequestException("Store with id " + id + " not found");
        }
        return store;
    }

    public List<Staff> findByName(String name) {
        return JpaUtil.execute(em ->
                em.createQuery("select s from Staff s where s.firstName like :name or s.lastName like :name", Staff.class)
                        .setParameter("name", "%" + name + "%")
                        .getResultList()
        );
    }

    public Address getAddressByStaffId(Integer id) {
        return JpaUtil.execute(em -> {
            Staff staff = em.find(Staff.class, id);
            if (staff == null) {
                throw new BadRequestException("Staff with id " + id + " not found");
            }
            return staff.getAddress();
        });
    }

    public long getActiveStaffCount() {
        return JpaUtil.execute(em ->
                em.createQuery("select count(s) from Staff s where s.active = true", Long.class)
                        .getSingleResult()
        );
    }

    public long getInactiveStaffCount() {
        return JpaUtil.execute(em ->
                em.createQuery("select count(s) from Staff s where s.active = false", Long.class)
                        .getSingleResult()
        );


    }
}
