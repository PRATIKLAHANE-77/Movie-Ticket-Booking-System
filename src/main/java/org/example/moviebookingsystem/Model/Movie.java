package org.example.moviebookingsystem.Model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.Features;
import org.example.moviebookingsystem.Enums.Language;

import java.time.Year;
@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String name;
    private int rating;
    private Year releaseYear;
    private String genre;
    private String director;
    private String cast;
    @Enumerated
    private Features features;
    @Enumerated
    private Language language;
}
