package gov.iti.jets.dto;

import gov.iti.jets.model.FilmRating;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

public final class Dtos {

    private Dtos() {
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class ActorDto {
        private Integer id;
        private String firstName;
        private String lastName;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class AddressDto {
        private Integer id;
        private String address;
        private String address2;
        private String district;
        private Integer cityId;
        private String postalCode;
        private String phone;
        private String location;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CategoryDto {
        private Integer id;
        private String name;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CityDto {
        private Integer id;
        private String name;
        private Integer countryId;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CountryDto {
        private Integer id;
        private String name;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CustomerDto {
        private Integer id;
        private Integer storeId;
        private String firstName;
        private String lastName;
        private String email;
        private Integer addressId;
        private Boolean active;
        private Instant createDate;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class FilmDto {
        private Integer id;
        private String title;
        private String description;
        private Integer releaseYear;
        private Integer languageId;
        private Integer originalLanguageId;
        private Integer rentalDuration;
        private BigDecimal rentalRate;
        private Integer length;
        private BigDecimal replacementCost;
        private FilmRating rating;
        private String specialFeatures;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class FilmActorDto {
        private Integer actorId;
        private Integer filmId;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class FilmCategoryDto {
        private Integer filmId;
        private Integer categoryId;
        private Instant lastUpdate;
    }



    @Getter
    @Setter
    @NoArgsConstructor
    public static class InventoryDto {
        private Integer id;
        private Integer filmId;
        private Integer storeId;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class LanguageDto {
        private Integer id;
        private String name;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class PaymentDto {
        private Integer id;
        private Integer customerId;
        private Integer staffId;
        private Integer rentalId;
        private BigDecimal amount;
        private Instant paymentDate;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class RentalDto {
        private Integer id;
        private Instant rentalDate;
        private Integer inventoryId;
        private Integer customerId;
        private Instant returnDate;
        private Integer staffId;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class StaffDto {
        private Integer id;
        private String firstName;
        private String lastName;
        private Integer addressId;
        private byte[] picture;
        private String email;
        private Integer storeId;
        private Boolean active;
        private String username;
        private String password;
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class StoreDto {
        private Integer id;
        private Integer managerStaffId;
        private Integer addressId;
        private Instant lastUpdate;
    }
}
