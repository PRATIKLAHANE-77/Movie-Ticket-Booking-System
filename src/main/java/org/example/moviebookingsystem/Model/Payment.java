package org.example.moviebookingsystem.Model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.example.moviebookingsystem.Enums.PaymentMode;
import org.example.moviebookingsystem.Enums.Status;

import java.util.Date;
@Entity
@Getter
@Setter
public class Payment extends BaseModel{
    int referenceNumber;
    private Date PaymentTime;
    @Enumerated
    private PaymentMode mode;
    private long amount;
    @Enumerated
    private Status status;
}
