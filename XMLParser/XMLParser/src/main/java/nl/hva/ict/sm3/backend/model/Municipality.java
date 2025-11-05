package nl.hva.ict.sm3.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "municipality",
        uniqueConstraints = @UniqueConstraint(columnNames = {"name"}))
public class Municipality {

    @Id
    private long regionNumber;
    private String name;


    @ManyToOne
    @JoinColumn(name = "constituency_id") // FK to Constituency
    @JsonBackReference
    private Constituency constituency;



    public Municipality() {}

    public Municipality(String name, Constituency constituency, long regionNumber) {
        this.name = name;
        this.constituency = constituency;
        this.regionNumber = regionNumber;

    }


    // Getters and setters

    public long getRegionNumber() {
        return regionNumber;
    }

    public void setRegionNumber(long regionNumber) {
        this.regionNumber = regionNumber;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Constituency getConstituency() { return constituency; }
    public void setConstituency(Constituency constituency) { this.constituency = constituency; }

    public Long getConstituencyId() {
        return constituency != null ? constituency.getId() : null;
    }

}
