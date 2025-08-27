package org.example.moviebookingsystem.Model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.Features;

import java.util.List;
@Entity
@Getter
@Setter
public class Screen extends BaseModel{
    private String name;
    @OneToMany
    private List<Seat> seats;
    @Enumerated
    @ElementCollection
    List<Features> featuresList;
}
