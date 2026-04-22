package gov.iti.jets.mapper;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.model.*;

public class EntityMapper {

    public Dtos.ActorDto toDto(Actor e) {
        Dtos.ActorDto d = new Dtos.ActorDto();
        d.setId(e.getId());
        d.setFirstName(e.getFirstName());
        d.setLastName(e.getLastName());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.AddressDto toDto(Address e) {
        Dtos.AddressDto d = new Dtos.AddressDto();
        d.setId(e.getId());
        d.setAddress(e.getAddress());
        d.setAddress2(e.getAddress2());
        d.setDistrict(e.getDistrict());
        d.setCityId(e.getCity() != null ? e.getCity().getId() : null);
        d.setPostalCode(e.getPostalCode());
        d.setPhone(e.getPhone());
        d.setLocation(e.getLocation() != null ? e.getLocation().toText() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.CategoryDto toDto(Category e) {
        Dtos.CategoryDto d = new Dtos.CategoryDto();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.CityDto toDto(City e) {
        Dtos.CityDto d = new Dtos.CityDto();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setCountryId(e.getCountry() != null ? e.getCountry().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.CountryDto toDto(Country e) {
        Dtos.CountryDto d = new Dtos.CountryDto();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.CustomerDto toDto(Customer e) {
        Dtos.CustomerDto d = new Dtos.CustomerDto();
        d.setId(e.getId());
        d.setStoreId(e.getStore() != null ? e.getStore().getId() : null);
        d.setFirstName(e.getFirstName());
        d.setLastName(e.getLastName());
        d.setEmail(e.getEmail());
        d.setAddressId(e.getAddress() != null ? e.getAddress().getId() : null);
        d.setActive(e.getActive());
        d.setCreateDate(e.getCreateDate());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.FilmDto toDto(Film e) {
        Dtos.FilmDto d = new Dtos.FilmDto();
        d.setId(e.getId());
        d.setTitle(e.getTitle());
        d.setDescription(e.getDescription());
        d.setReleaseYear(e.getReleaseYear());
        d.setLanguageId(e.getLanguage() != null ? e.getLanguage().getId() : null);
        d.setOriginalLanguageId(e.getOriginalLanguage() != null ? e.getOriginalLanguage().getId() : null);
        d.setRentalDuration(e.getRentalDuration());
        d.setRentalRate(e.getRentalRate());
        d.setLength(e.getLength());
        d.setReplacementCost(e.getReplacementCost());
        d.setRating(e.getRating());
        d.setSpecialFeatures(e.getSpecialFeatures());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.FilmActorDto toDto(FilmActor e) {
        Dtos.FilmActorDto d = new Dtos.FilmActorDto();
        d.setActorId(e.getActor() != null ? e.getActor().getId() : null);
        d.setFilmId(e.getFilm() != null ? e.getFilm().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.FilmCategoryDto toDto(FilmCategory e) {
        Dtos.FilmCategoryDto d = new Dtos.FilmCategoryDto();
        d.setFilmId(e.getFilm() != null ? e.getFilm().getId() : null);
        d.setCategoryId(e.getCategory() != null ? e.getCategory().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }



    public Dtos.InventoryDto toDto(Inventory e) {
        Dtos.InventoryDto d = new Dtos.InventoryDto();
        d.setId(e.getId());
        d.setFilmId(e.getFilm() != null ? e.getFilm().getId() : null);
        d.setStoreId(e.getStore() != null ? e.getStore().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.LanguageDto toDto(Language e) {
        Dtos.LanguageDto d = new Dtos.LanguageDto();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.PaymentDto toDto(Payment e) {
        Dtos.PaymentDto d = new Dtos.PaymentDto();
        d.setId(e.getId());
        d.setCustomerId(e.getCustomer() != null ? e.getCustomer().getId() : null);
        d.setStaffId(e.getStaff() != null ? e.getStaff().getId() : null);
        d.setRentalId(e.getRental() != null ? e.getRental().getId() : null);
        d.setAmount(e.getAmount());
        d.setPaymentDate(e.getPaymentDate());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.RentalDto toDto(Rental e) {
        Dtos.RentalDto d = new Dtos.RentalDto();
        d.setId(e.getId());
        d.setRentalDate(e.getRentalDate());
        d.setInventoryId(e.getInventory() != null ? e.getInventory().getId() : null);
        d.setCustomerId(e.getCustomer() != null ? e.getCustomer().getId() : null);
        d.setReturnDate(e.getReturnDate());
        d.setStaffId(e.getStaff() != null ? e.getStaff().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.StaffDto toDto(Staff e) {
        Dtos.StaffDto d = new Dtos.StaffDto();
        d.setId(e.getId());
        d.setFirstName(e.getFirstName());
        d.setLastName(e.getLastName());
        d.setAddressId(e.getAddress() != null ? e.getAddress().getId() : null);
        d.setPicture(e.getPicture());
        d.setEmail(e.getEmail());
        d.setStoreId(e.getStore() != null ? e.getStore().getId() : null);
        d.setActive(e.getActive());
        d.setUsername(e.getUsername());
        d.setPassword(e.getPassword());
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }

    public Dtos.StoreDto toDto(Store e) {
        Dtos.StoreDto d = new Dtos.StoreDto();
        d.setId(e.getId());
        d.setManagerStaffId(e.getManagerStaff() != null ? e.getManagerStaff().getId() : null);
        d.setAddressId(e.getAddress() != null ? e.getAddress().getId() : null);
        d.setLastUpdate(e.getLastUpdate());
        return d;
    }
}
