package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.Features;

import java.util.List;

public class Screen extends BaseModel{
    private String name;
    private List<Seat> seats;
    List<Features> featuresList;
}
