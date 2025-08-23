package org.example.moviebookingsystem.Model;

import org.example.moviebookingsystem.Enums.PaymentMode;
import org.example.moviebookingsystem.Enums.Status;

import java.util.Date;

public class Payment extends BaseModel{
    int referenceNumber;
    private Date PaymentTime;
    private PaymentMode mode;
    private long amount;
    private Status status;
}
