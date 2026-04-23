package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Customer;
import gov.iti.jets.model.Payment;
import gov.iti.jets.model.Rental;
import gov.iti.jets.model.Staff;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class PaymentDao {

    public Payment save(Dtos.PaymentDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Payment entity = toEntity(dto);
            entity.setId(null);
            entity.setCustomer(findCustomer(em, dto.getCustomerId()));
            entity.setStaff(findStaff(em, dto.getStaffId()));
            entity.setRental(findOptionalRental(em, dto.getRentalId()));
            em.persist(entity);
            return entity;
        });
    }

    public Payment update(Dtos.PaymentDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Payment existing = em.find(Payment.class, dto.getId());
            Payment entity = toEntity(dto);
            entity.setCustomer(findCustomer(em, dto.getCustomerId()));
            entity.setStaff(findStaff(em, dto.getStaffId()));
            entity.setRental(findOptionalRental(em, dto.getRentalId()));
            if (existing != null) {
                entity.setPaymentDate(existing.getPaymentDate());
            }
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Payment entity = em.find(Payment.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Payment> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Payment.class, id))
        );
    }

    public List<Payment> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Payment e", Payment.class)
                        .getResultList()
        );
    }

    private Payment toEntity(Dtos.PaymentDto dto) {
        Payment entity = new Payment();
        entity.setId(dto.getId());
        entity.setAmount(dto.getAmount());
        entity.setPaymentDate(dto.getPaymentDate());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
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

    private Rental findOptionalRental(EntityManager em, Integer id) {
        if (id == null) {
            return null;
        }
        Rental rental = em.find(Rental.class, id);
        if (rental == null) {
            throw new BadRequestException("Rental with id " + id + " not found");
        }
        return rental;
    }
}
