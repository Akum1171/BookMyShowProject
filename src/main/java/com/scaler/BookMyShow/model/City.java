package com.scaler.BookMyShow.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class City extends BaseModel{

    @Column(name = "CityName")
    private String name;

    @OneToMany// what will do, it will create a city foregin key into the Theatre table, basically create the mapping between city table and theatre table
    private List<Theatre> theatres;
}
