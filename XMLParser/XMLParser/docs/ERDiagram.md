``` mermaid
erDiagram

    Party {
        int PartyId PK
        string PartyName
    }

    Candidate {
        int CandidateId PK
        string FirstName
        string LastName
        int PartyId FK
    }

    National {
        int NationalId PK
        string Name
    }

    Constituency {
        int ConstituencyId PK
        int NationalId FK
        string Name
    }

    Municipality {
        int MunicipalityId PK
        int ConstituencyId FK
        string Name
    }

    PollingStation {
        int PollingStationId PK
        int MunicipalityId FK
        string Name
    }

    CandidateVotes {
        int Id PK
        int CandidateId FK
        string Level
        int NationalId
        int ConstituencyId
        int MunicipalityId
        int PollingStationId
        int Votes
    }

    PartyVotes {
        int Id PK
        int PartyId FK
        string Level
        int NationalId
        int VotesConstituency
        int ConstituencyId
        int VotesMunicipality
        int MunicipalityId
        int VotesPollingStation
        int PollingStationId
        int Votes
    }

    %% Relationships
    Party ||--o{ Candidate : "has"
    Candidate ||--o{ CandidateVotes : "receives"
    Party ||--o{ PartyVotes : "receives"

    National ||--o{ Constituency : "contains"
    Constituency ||--o{ Municipality : "contains"
    Municipality ||--o{ PollingStation : "contains"

    National ||--o{ CandidateVotes : "aggregated in"
    Constituency ||--o{ CandidateVotes : "aggregated in"
    Municipality ||--o{ CandidateVotes : "aggregated in"
    PollingStation ||--o{ CandidateVotes : "aggregated in"

    National ||--o{ PartyVotes : "aggregated in"
    Constituency ||--o{ PartyVotes : "aggregated in"
    Municipality ||--o{ PartyVotes : "aggregated in"
    PollingStation ||--o{ PartyVotes : "aggregated in"
