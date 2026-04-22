package gov.iti.jets.model;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "language")
@Getter
@Setter
@NoArgsConstructor
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "language_id")
    private Integer id;

    @Column(name = "name", nullable = false, length = 20)
    private String name;
    @UpdateTimestamp

    @Column(name = "last_update", nullable = false,columnDefinition = "TIMESTAMP")
    private Instant lastUpdate;

    @JsonbTransient
    @OneToMany(mappedBy = "language", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Film> spokenFilms = new LinkedHashSet<>();

    @JsonbTransient
    @OneToMany(mappedBy = "originalLanguage", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Film> originalFilms = new LinkedHashSet<>();
}
