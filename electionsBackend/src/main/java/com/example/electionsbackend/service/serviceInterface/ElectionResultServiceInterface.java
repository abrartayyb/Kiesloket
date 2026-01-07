package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.CandidateResultsDto;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PagingResult;

public interface ElectionResultServiceInterface {
    PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId, DataLevel dataLevel, String location);
    
    default PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId, DataLevel dataLevel) {
        return returnTotalPartyVotes(electionId, dataLevel, null);
    }

    PagingResult<CandidateResultsDto> returnCandidateVotes(String electionId, DataLevel dataLevel, String location);
    
    default PagingResult<CandidateResultsDto> returnCandidateVotes(String electionId, DataLevel dataLevel) {
        return returnCandidateVotes(electionId, dataLevel, null);
    }
}
