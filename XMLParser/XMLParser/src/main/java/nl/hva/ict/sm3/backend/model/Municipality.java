package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality")
public class Municipality {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long municipalityId;
    private long ConstituencyId;
    private String Name;

    public Municipality(String name, long municipalityId, long constituencyId) {

        this.municipalityId = municipalityId;
        this.ConstituencyId = constituencyId;
        this.Name = name;
    }

    public Municipality() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getMunicipalityId() {
        return municipalityId;
    }

    public void setMunicipalityId(long municipalityId) {
        this.municipalityId = municipalityId;
    }

    public long getConstituencyId() {
        return ConstituencyId;
    }

    public void setConstituencyId(long constituencyId) {
        ConstituencyId = constituencyId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
}
