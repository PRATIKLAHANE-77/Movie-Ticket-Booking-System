package org.example.moviebookingsystem.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.Status;

import java.util.Date;
import java.util.List;
@Entity
@Getter
@Setter
public class Booking extends BaseModel{
    @ManyToOne
    private User user;
    @ManyToOne
    private Show show;
    @OneToMany
    private List<ShowSeat> bookedSeats;
    @OneToMany
    private List<Payment> payments;
    @Enumerated
    private Status status;
    private long totalAmount;
    private Date timing;
}
