package org.example.moviebookingsystem.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.Language;
import org.hibernate.annotations.ManyToAny;

import java.util.Date;
import java.util.List;
@Entity(name = "movie_show")
@Getter
@Setter
public class Show extends BaseModel{
    @ManyToOne
    private Movie movie;
    @ManyToOne
    private Theater theater;
    private Date date;
    @ManyToOne
    private Screen screen;
    @Enumerated
    private Language language;
    @OneToMany
    private List<ShowSeat> showSeat;
    @OneToMany
    private List<ShowSeatType> showSeatType;
}
