package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.enumm.TicketStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
public class Ticket extends BaseModel{

    private double totalAmount;
    private LocalDateTime timeOfBooking;

    @ManyToMany
    private List<ShowSeat> showSeats;

    @ManyToOne
    private Show show;


    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus;

}
/*
 1ticket for 1 show
 1show can have multiple ticket


        Ticket Show
        1      1
        M      1

        Ticket ShowSeat
        1      M
        M     1


        2 Way Mapping
        User -> Ticket
        Ticket -> User

        1 Way Mapping
        User -> Ticket

 */
