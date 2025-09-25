package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Entity
@Table(name = "parties")
public class Party {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int partyId;

    @Column(name = "party_name", nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "party_discription", nullable = false, length = 300)
    private String discription;

    @Column(name = "logo_url", unique = true)
    private String logo;


    public Party(String name, String discription, String logo) {
        this.partyId = partyId;
        this.name = name;
        this.discription = discription;
        this.logo = logo;
    }

public Party() {
}


}
