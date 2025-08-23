package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.Status;

public class ShowSeat extends BaseModel{
    private Show show;
    private Seat seat;
//    private int price; Not optimised coz per seat price not changes, changing for only certain seats
    private Status status;
}
