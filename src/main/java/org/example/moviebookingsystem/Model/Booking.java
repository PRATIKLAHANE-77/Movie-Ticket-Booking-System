package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.Status;

import java.util.Date;
import java.util.List;

public class Booking extends BaseModel{
    private User user;
    private Show show;
    private List<ShowSeat> bookedSeats;
    private List<Payment> payments;
    private Status status;
    private long totalAmount;
    private Date timing;
}
