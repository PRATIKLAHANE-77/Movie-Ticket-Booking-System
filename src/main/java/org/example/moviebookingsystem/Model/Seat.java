package org.example.moviebookingsystem.Model;

public class Seat extends BaseModel{
    private String name;
    private int rowNo;
    private int colNo;
    private SeatType seatType; // created SeatType class coz SeatType name may vary from theater to theater.
}
