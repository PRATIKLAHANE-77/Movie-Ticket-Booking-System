package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.Features;
import org.example.moviebookingsystem.Enums.Language;

import java.time.Year;

public class Movie extends BaseModel{
    private String name;
    private int rating;
    private Year releaseYear;
    private String genre;
    private String director;
    private String cast;
    private Features features;
    private Language language;
}
