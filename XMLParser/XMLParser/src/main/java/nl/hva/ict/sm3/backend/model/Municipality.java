package nl.hva.ict.sm3.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "municipality")
public class Municipality {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "constituency_id") // FK to Constituency
    @JsonBackReference
    private Constituency constituency;

    public Municipality() {}

    public Municipality(String name, Constituency constituency) {
        this.name = name;
        this.constituency = constituency;
    }

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Constituency getConstituency() { return constituency; }
    public void setConstituency(Constituency constituency) { this.constituency = constituency; }

    public long getConstituencyId() {
        return constituency.getId();
    }
}
