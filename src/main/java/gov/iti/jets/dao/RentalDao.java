package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Customer;
import gov.iti.jets.model.Inventory;
import gov.iti.jets.model.Rental;
import gov.iti.jets.model.Staff;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class RentalDao {

    public Rental save(Dtos.RentalDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Rental entity = toEntity(dto);
            entity.setId(null);
            entity.setInventory(findInventory(em, dto.getInventoryId()));
            entity.setCustomer(findCustomer(em, dto.getCustomerId()));
            entity.setStaff(findStaff(em, dto.getStaffId()));
            em.persist(entity);
            return entity;
        });
    }

    public Rental update(Dtos.RentalDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Rental entity = toEntity(dto);
            entity.setInventory(findInventory(em, dto.getInventoryId()));
            entity.setCustomer(findCustomer(em, dto.getCustomerId()));
            entity.setStaff(findStaff(em, dto.getStaffId()));
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Rental entity = em.find(Rental.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Rental> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Rental.class, id))
        );
    }

    public List<Rental> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Rental e", Rental.class)
                        .getResultList()
        );
    }

    private Rental toEntity(Dtos.RentalDto dto) {
        Rental entity = new Rental();
        entity.setId(dto.getId());
        entity.setRentalDate(dto.getRentalDate());
        entity.setReturnDate(dto.getReturnDate());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Inventory findInventory(EntityManager em, Integer id) {
        Inventory inventory = em.find(Inventory.class, id);
        if (inventory == null) {
            throw new BadRequestException("Inventory with id " + id + " not found");
        }
        return inventory;
    }

    private Customer findCustomer(EntityManager em, Integer id) {
        Customer customer = em.find(Customer.class, id);
        if (customer == null) {
            throw new BadRequestException("Customer with id " + id + " not found");
        }
        return customer;
    }

    private Staff findStaff(EntityManager em, Integer id) {
        Staff staff = em.find(Staff.class, id);
        if (staff == null) {
            throw new BadRequestException("Staff with id " + id + " not found");
        }
        return staff;
    }
}
