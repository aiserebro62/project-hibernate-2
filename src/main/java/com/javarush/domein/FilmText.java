package com.javarush.domein;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.glassfish.jaxb.core.v2.TODO;
import org.hibernate.annotations.Type;

@Getter
@Setter
@Entity
@Table(schema = "movie", name = "film_text")
public class FilmText {
    @Id
    @Column(name = "film_id")
    private Short id;

    @OneToOne
    @JoinColumn(name = "film_id")
    private Film film;

    @Column(name = "title")
    private String title;

    @Column(name = "description", columnDefinition = "text")
    @Type(type = "text")
    private String description;

}
