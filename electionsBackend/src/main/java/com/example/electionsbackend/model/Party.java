package com.example.electionsbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Entity
public class Party {
    @Id
    @Column(name = "party_id")
    private int partId;
    private String name;
    private String discription;
    private String logo;


}
