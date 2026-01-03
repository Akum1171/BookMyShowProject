package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.enumm.SeatType;
import com.scaler.BookMyShow.enumm.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;// bcs single enum that why i did not use @ElementCollection annotation

    @Enumerated(EnumType.STRING)
    private Status status;


}
