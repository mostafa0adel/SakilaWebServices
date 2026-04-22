package gov.iti.jets.model;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "store")
@Getter
@Setter
@NoArgsConstructor
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id")
    private Integer id;

    @OneToOne(optional = false)
    @JoinColumn(name = "manager_staff_id", nullable = false, unique = true)
    private Staff managerStaff;

    @ManyToOne(fetch = FetchType.LAZY, optional = false ,cascade =CascadeType.ALL)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
    @UpdateTimestamp

    @Column(name = "last_update", nullable = false, columnDefinition = "TIMESTAMP")
    private Instant lastUpdate;

    @JsonbTransient
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Staff> staffMembers = new LinkedHashSet<>();

    @JsonbTransient
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Customer> customers = new LinkedHashSet<>();

    @JsonbTransient
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Inventory> inventoryItems = new LinkedHashSet<>();
}
