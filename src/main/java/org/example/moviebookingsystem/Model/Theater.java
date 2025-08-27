package org.example.moviebookingsystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Theater extends BaseModel{
    private String name;
    private String address;
    private int rating;
    @OneToMany
    List<Screen> screens;
    @ManyToMany
    List<Movie> movies;
}
