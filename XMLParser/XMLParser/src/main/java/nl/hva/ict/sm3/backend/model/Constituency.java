package nl.hva.ict.sm3.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "constituency",
        uniqueConstraints = @UniqueConstraint(columnNames = {"name"}))
public class Constituency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Transient
    private long regionNumber;
    private String name;

    @ManyToOne
    @JoinColumn(name = "national_id") // FK to national
    @JsonBackReference
    private National national;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "election_id")
    private  Election election;

    @OneToMany(mappedBy = "constituency", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Municipality> municipalities = new ArrayList<>();

    public Constituency() {}

    public Constituency(String name, long regionNumber) {
        this.name = name;
        this.regionNumber = regionNumber;
    }


    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getRegionNumber() { return regionNumber; }
    public void setRegionNumber(long regionNumber) { this.regionNumber = regionNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public National getNational() { return national; }
    public void setNational(National national) { this.national = national; }

    public List<Municipality> getMunicipalities() { return municipalities; }
    public void setMunicipalities(List<Municipality> municipalities) { this.municipalities = municipalities; }

    public void addMunicipality(Municipality municipality) {
        municipalities.add(municipality);
        municipality.setConstituency(this);
    }

    public void removeMunicipality(Municipality municipality) {
        municipalities.remove(municipality);
        municipality.setConstituency(null);
    }
    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
