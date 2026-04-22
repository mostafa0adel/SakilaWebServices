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
@Table(
        name = "rental",
        uniqueConstraints = @UniqueConstraint(columnNames = {"rental_date", "inventory_id", "customer_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rental_id")
    private Integer id;
    @Column(name = "rental_date", nullable = false)
    private Instant rentalDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false ,cascade =CascadeType.ALL)
    @JoinColumn(name = "inventory_id", nullable = false)
    private Inventory inventory;

    @ManyToOne(fetch = FetchType.LAZY, optional = false ,cascade =CascadeType.ALL)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "return_date", columnDefinition = "TIMESTAMP")
    private Instant returnDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false ,cascade =CascadeType.ALL)
    @JoinColumn(name = "staff_id", nullable = false)
    private Staff staff;
    @UpdateTimestamp
    @Column(name = "last_update", nullable = false, columnDefinition = "TIMESTAMP")
    private Instant lastUpdate;

    @JsonbTransient
    @OneToMany(mappedBy = "rental", cascade = CascadeType.ALL)
    private Set<Payment> payments = new LinkedHashSet<>();
}
