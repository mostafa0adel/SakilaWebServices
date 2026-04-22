package gov.iti.jets.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "film_text")
@Getter
@Setter
@NoArgsConstructor
public class FilmText {

    @Id
    @Column(name = "film_id")
    private Integer id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;
    @Lob
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    @OneToOne
    @MapsId
    @JoinColumn(name = "film_id")
    private Film film;
}
