package org.example.moviebookingsystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Seat extends BaseModel{
    private String name;
    private int seatRow;
    private int seatColumn;
    @ManyToOne
    private SeatType seatType; // created SeatType class coz SeatType name may vary from theater to theater.
}
