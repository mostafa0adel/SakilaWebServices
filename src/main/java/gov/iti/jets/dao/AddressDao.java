package gov.iti.jets.dao;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.Address;
import gov.iti.jets.model.City;
import gov.iti.jets.model.Customer;
import gov.iti.jets.model.Staff;
import gov.iti.jets.model.Store;
import gov.iti.jets.util.JpaUtil;
import jakarta.ws.rs.BadRequestException;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;

import java.util.List;
import java.util.Optional;

public class AddressDao {

    public Address save(Dtos.AddressDto addressdto) {
        return JpaUtil.executeInTransaction(em -> {
            Address entity = toEntity(addressdto);
            entity.setId(null);
            City city = em.find(City.class, addressdto.getCityId());
            if (city == null) {
                throw new BadRequestException("City with id " + addressdto.getCityId() + " not found");
            }
            entity.setCity(city);
            em.persist(entity);
            return entity;
        });
    }

    public Address update(Dtos.AddressDto addressdto) {
        return JpaUtil.executeInTransaction(em ->
                {
                    City city = em.find(City.class, addressdto.getCityId());
                    if (city == null) {
                        throw new BadRequestException("City with id " + addressdto.getCityId() + " not found");
                    }
                    Address entity = toEntity(addressdto);
                    entity.setCity(city);
                    em.merge(entity);
                    return entity;
                }
        );
    }

    public void deleteById(Integer id) {
        JpaUtil.executeInTransaction(em -> {
            Address entity = em.find(Address.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    public Optional<Address> findById(Integer id) {
        return JpaUtil.execute(em ->
                Optional.ofNullable(em.find(Address.class, id))
        );
    }

    public List<Address> findAll() {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Address e", Address.class)
                        .getResultList()
        );
    }
    private Address toEntity(Dtos.AddressDto dto) {
        Address entity = new Address();
        entity.setId(dto.getId());
        entity.setAddress(dto.getAddress());
        entity.setAddress2(dto.getAddress2());
        entity.setDistrict(dto.getDistrict());
        entity.setPostalCode(dto.getPostalCode());
        entity.setPhone(dto.getPhone());
        entity.setLocation(parsePoint(dto.getLocation()));
        entity.setLastUpdate(dto.getLastUpdate());
        return entity;
    }

    private Point parsePoint(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return (Point) new WKTReader().read(value);
        } catch (ParseException ex) {
            throw new BadRequestException("Invalid WKT point value: " + value, ex);
        }
    }
    public List<Store> getStoreByAddress(Integer id) {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Store e where e.address.id = :id", Store.class)
                        .setParameter("id", id)
                        .getResultList()
        );
    }
    public List<Staff> getStaffByAddress(Integer id) {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Staff e where e.address.id = :id", Staff.class)
                        .setParameter("id", id)
                        .getResultList()
        );
    }
    public List<Customer> getCustomerByAddress(Integer id) {
        return JpaUtil.execute(em ->
                em.createQuery("select e from Customer e where e.address.id = :id", Customer.class)
                        .setParameter("id", id)
                        .getResultList()
        );
    }

}