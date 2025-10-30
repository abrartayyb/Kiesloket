package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;
 @Entity
    @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
    @DiscriminatorColumn(name = "vote_type")
    public abstract class MunicipalityVotes {
        @Id
        @GeneratedValue
        private Long id;

//        private String municipalityName;
        private long votes;

    }


