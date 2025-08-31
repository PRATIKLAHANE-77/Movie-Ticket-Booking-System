package org.example.moviebookingsystem.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.BookingStatus;
import org.example.moviebookingsystem.Enums.SeatStatus;

import java.util.Date;
import java.util.List;
@Entity
@Getter
@Setter
public class Booking extends BaseModel{
    @ManyToOne
    private User bookedBy;
    @ManyToOne
    private Show show;
    @OneToMany
//    check why insctructor writted many to many
    private List<ShowSeat> bookedSeats;
    @OneToMany
    private List<Payment> payments;
    @Enumerated
    private SeatStatus seatStatus;
    private long totalAmount;
    private Date bookingDate;
    @Enumerated
    private BookingStatus bookingStatus;
}
