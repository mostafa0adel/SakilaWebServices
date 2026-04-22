package gov.iti.jets.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

import jakarta.persistence.FetchType;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "film_category")
@Getter
@Setter
@NoArgsConstructor
public class FilmCategory {

    @EmbeddedId
    private FilmCategoryId id = new FilmCategoryId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("filmId")
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("categoryId")
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    @UpdateTimestamp
    @Column(name = "last_update", nullable = false,columnDefinition = "TIMESTAMP")
    private Instant lastUpdate;
}
