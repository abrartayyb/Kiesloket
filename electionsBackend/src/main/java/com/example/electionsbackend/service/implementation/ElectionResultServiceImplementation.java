package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.dto.request.DataLevel;

import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;


public class ElectionResultServiceImplementation implements ElectionResultServiceInterface {
    /**
     * Count total votes for a party from its members -- exclude uncounted votes and rejected votes when they are in the available data
     * Not necessary for municipality and polling station level as those already have a separate table with the party total.
     *
     * @return total votes per party
     */
    private long countTotalPartyVotes(String electionId, DataLevel dataLevel) {
        // get all members with a certain party id (
        // get the amount of votes per member (long value)
        // add all the votes to return the totalPartyVotes (long value)
    }

    /**
     * Return total party votes using PartyResultPaging
     * if the selected datal
     *
     * @param electionId
     * @return Pageable PartyResultDtos
     */
    public PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId) {
        DataLevel dataLevel = DataLevel.national;
        countTotalPartyVotes(electionId, dataLevel);
    }
}
