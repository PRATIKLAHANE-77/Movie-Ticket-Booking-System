package org.example.moviebookingsystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.SeatStatus;
@Entity
@Getter
@Setter
public class ShowSeat extends BaseModel{
    @ManyToOne
    private Show show;
    @ManyToOne
    private Seat seat;
//    private int price; Not optimised coz per seat price not changes, changing for only certain seats
@Enumerated
    private SeatStatus seatStatus;
}
