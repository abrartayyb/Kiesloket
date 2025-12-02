package nl.hva.ict.sm3.backend.Dto.record;

import nl.hva.ict.sm3.backend.model.Party;

public record HomePartyRecord(String partyName,
                              int votes, String contestName){}
