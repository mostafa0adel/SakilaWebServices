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
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "film_actor")
@Getter
@Setter
@NoArgsConstructor
public class FilmActor {

    @EmbeddedId
    private FilmActorId id = new FilmActorId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("actorId")
    @JoinColumn(name = "actor_id", nullable = false)
    private Actor actor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("filmId")
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;
@UpdateTimestamp
    @Column(name = "last_update", nullable = false,columnDefinition = "TIMESTAMP")
    private Instant lastUpdate;
}
