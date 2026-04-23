package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.*;
import gov.iti.jets.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;

import java.util.List;
import java.util.Optional;

public class CustomerDao {

    public Customer save(Dtos.CustomerDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Customer entity = toEntity(dto);
            entity.setId(null);
            entity.setStore(findStore(em, dto.getStoreId()));
            entity.setAddress(findAddress(em, dto.getAddressId()));
            em.persist(entity);
            return entity;
        });
    }

    public Customer update(Dtos.CustomerDto dto) {
        return JpaUtil.executeInTransaction(em -> {
            Customer existing = em.find(Customer.class, dto.getId());
            Customer entity = toEntity(dto);
            entity.setStore(findStore(em, dto.getStoreId()));
            entity.setAddress(findAddress(em, dto.getAddressId()));
            if (existing != null) {
                entity.setCreateDate(existing.getCreateDate());
            }
            return em.merge(entity);
        });
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Customer entity = em.find(Customer.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Customer> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Customer.class, id))
        );
    }

    public List<Customer> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Customer e", Customer.class)
                        .getResultList()
        );
    }

    private Customer toEntity(Dtos.CustomerDto dto) {
        Customer entity = new Customer();
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setActive(dto.getActive());
        entity.setCreateDate(dto.getCreateDate());
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Store findStore(EntityManager em, Integer id) {
        Store store = em.find(Store.class, id);
        if (store == null) {
            throw new BadRequestException("Store with id " + id + " not found");
        }
        return store;
    }

    private Address findAddress(EntityManager em, Integer id) {
        Address address = em.find(Address.class, id);
        if (address == null) {
            throw new BadRequestException("Address with id " + id + " not found");
        }
        return address;
    }

    public List<Payment> findPayments(Integer customerId) {
        String query = "from Payment p where p.customer.id = :customerId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Payment.class)
                        .setParameter("customerId", customerId)
                        .getResultList()
        );
    }

    public List<Rental> findRentals(Integer customerId) {
        String query = "from Rental r where r.customer.id = :customerId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Rental.class)
                        .setParameter("customerId", customerId)
                        .getResultList()
        );
    }

    public Address getAddress(Integer customerId) {
        String query = "from Customer c join c.address a where c.id = :customerId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Address.class)
                        .setParameter("customerId", customerId)
                        .getSingleResult()
        );
    }

    public Store getStore(Integer customerId) {
        String query = "from Customer c join c.store s where c.id = :customerId";
        return JpaUtil.execute(em ->
                em.createQuery(query, Store.class)
                        .setParameter("customerId", customerId)
                        .getSingleResult()
        );
    }

}
