package gov.iti.jets.dto;

import gov.iti.jets.model.FilmRating;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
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
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "ActorDto")
    public static class ActorDto {
        private Integer id;
        private String firstName;
        private String lastName;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "AddressDto")
    public static class AddressDto {
        private Integer id;
        private String address;
        private String address2;
        private String district;
        private Integer cityId;
        private String postalCode;
        private String phone;
        private String location;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "CategoryDto")
    public static class CategoryDto {
        private Integer id;
        private String name;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "CityDto")
    public static class CityDto {
        private Integer id;
        private String name;
        private Integer countryId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "CountryDto")
    public static class CountryDto {
        private Integer id;
        private String name;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "CustomerDto")
    public static class CustomerDto {
        private Integer id;
        private Integer storeId;
        private String firstName;
        private String lastName;
        private String email;
        private Integer addressId;
        private Boolean active;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant createDate;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "FilmDto")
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
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "FilmActorDto")
    public static class FilmActorDto {
        private Integer actorId;
        private Integer filmId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "FilmCategoryDto")
    public static class FilmCategoryDto {
        private Integer filmId;
        private Integer categoryId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }



    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "InventoryDto")
    public static class InventoryDto {
        private Integer id;
        private Integer filmId;
        private Integer storeId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "LanguageDto")
    public static class LanguageDto {
        private Integer id;
        private String name;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "PaymentDto")
    public static class PaymentDto {
        private Integer id;
        private Integer customerId;
        private Integer staffId;
        private Integer rentalId;
        private BigDecimal amount;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant paymentDate;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "RentalDto")
    public static class RentalDto {
        private Integer id;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant rentalDate;
        private Integer inventoryId;
        private Integer customerId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant returnDate;
        private Integer staffId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "StaffDto")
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
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "StoreDto")
    public static class StoreDto {
        private Integer id;
        private Integer managerStaffId;
        private Integer addressId;
        @XmlJavaTypeAdapter(InstantXmlAdapter.class)
        private Instant lastUpdate;
    }
}
