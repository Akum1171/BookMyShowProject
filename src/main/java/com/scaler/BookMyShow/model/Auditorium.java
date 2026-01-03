package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.enumm.AuditoriumFeature;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Auditorium extends BaseModel{

    private String name;
    private int capacity;
    @OneToMany
    private List<Show> shows;
    @OneToMany
    private List<Seat> seats;

    @ElementCollection// this annotation will do bcs these are the list of enum
    @Enumerated(EnumType.STRING)// it tells this is the enum and data comes string type
    private List<AuditoriumFeature> auditoriumFeatures;
}
