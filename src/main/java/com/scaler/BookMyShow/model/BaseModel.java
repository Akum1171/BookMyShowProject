package com.scaler.BookMyShow.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@MappedSuperclass
@Getter
@Setter
public abstract class BaseModel {

    @Id// it tells this attribute is the primary key of the table whichever table this attribute will go to for that table this attribute will be primary key
    @GeneratedValue(strategy = GenerationType.AUTO)// auto generated
    @Column(name = "ID")
    private int id;

}
