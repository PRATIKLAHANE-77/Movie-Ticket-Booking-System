package org.example.moviebookingsystem.Model;

import java.util.List;

public class Theater extends BaseModel{
    private String name;
    private String address;
    private int rating;
    List<Screen> screens;
    List<Movie> movies;
}
