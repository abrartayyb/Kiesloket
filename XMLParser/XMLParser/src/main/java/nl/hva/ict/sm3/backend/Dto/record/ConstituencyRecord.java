package nl.hva.ict.sm3.backend.Dto.record;

import nl.hva.ict.sm3.backend.model.Party;

//ref: https://blog.ashutoshkrris.in/dto-vs-record-in-java-which-should-you-use
// Records are designed to hold data in a concise and readable way, and they eliminate much of the boilerplate code that traditional classes, like DTOs, require.
public record ConstituencyRecord(long id, String partyName,
                                 int votes, String contestName) {

}