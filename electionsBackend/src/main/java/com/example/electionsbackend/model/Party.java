package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Entity
@Table(name = "parties")
public class Party {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int partyId;
    private String name;
    private String discription;
    private String logo;



    public Party() {
        this.partyId = partyId;
        this.name = name;
        this.discription = discription;
        this.logo = logo;
    }
}
