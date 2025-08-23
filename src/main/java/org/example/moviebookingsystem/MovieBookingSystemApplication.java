package org.example.moviebookingsystem;

import org.example.moviebookingsystem.Model.BaseModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MovieBookingSystemApplication {

    public static void main(String[] args) {

        SpringApplication.run(MovieBookingSystemApplication.class, args);
        System.out.println("Movie Booking System Started");
        BaseModel baseModel = new BaseModel();
//        baseModel.setId(1);
//        baseModel.setCreatedAt();
        System.out.println(baseModel.getId());
    }

}
