package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;

import java.util.List;

public interface ElectionResultServiceInterface {
    PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId, DataLevel dataLevel);
}
