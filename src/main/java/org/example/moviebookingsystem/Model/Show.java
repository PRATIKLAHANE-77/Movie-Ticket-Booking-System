package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.Language;

import java.util.Date;
import java.util.List;

public class Show extends BaseModel{
    private Movie movie;
    private Theater theater;
    private Date date;
    private Screen screen;
    private Language language;
    private List<ShowSeat> showSeat;
    private List<ShowSeatType> showSeatType;
}
