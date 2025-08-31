package org.example.moviebookingsystem.Model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.Features;
import org.example.moviebookingsystem.Enums.Language;

import java.time.Year;
import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String name;
    private int rating;
    private Year releaseYear;
    private String genre;
    private String director;
    @ManyToMany
    private List<Artist> cast;
    @Enumerated
    private Features features;
    @Enumerated
    private Language language;
}
