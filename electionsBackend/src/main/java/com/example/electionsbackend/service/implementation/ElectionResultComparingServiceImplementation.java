package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.service.serviceInterface.ElectionResultComparingServiceInterface;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;
import org.springframework.stereotype.Service;

@Service
public class ElectionResultComparingServiceImplementation implements ElectionResultComparingServiceInterface {
    private final ElectionResultServiceInterface electionResultServiceInterface;

    public ElectionResultComparingServiceImplementation(ElectionResultServiceInterface electionResultServiceInterface) {
        this.electionResultServiceInterface = electionResultServiceInterface;
    }
/**
 * NOTES TO SELF --- DataLevel edition:
 * - CANDIDATE:
 * -> candidates can be compared with different elections and all different available election levels -- including the candidate level itself
 * - MUNICIPALITY
 * -> Municipality results can only be compared with another municipality in the same year and both the same and other municipalities in all other years
 * - CONSTITUENCY
 * -> Constituency results can only be compared with another constituency in the same year and both the same and other constituencies in all other years
 * - PARTIES
 * -> Party results can only be compared on the data levels other than the party level
 * - NATIONAL
 * -> National election results can only be compared against other national election results
 * - POLLING STATION
 * -> PollingStation results can only be compared against the results of other polling stations. These can only be compared with another pollingStation in the same year and both the same and other pollingStations in all other years
 */
/**
 * NOTES TO SELF --- Return edition
 * - Should return the difference (in amount of votes) using a percentage, rounded to 2 decimals
 * - Should return the difference per party using pagination (put parties with the same Id together) for all dataLevels EXCEPT candidate --- these should be returned from the biggest party to the party with the least amount of votes
 * - Should return the difference per candidate for candidate dataLevel --- these should be returned from the biggest candidate to the candidate with the least amount of votes
 */

/**
 * Check data level request and apply proper query
 */


/**
 * Checks for comparing an area/level within different years
 * - Check if selected election Ids are not the same
 *
 *  Depends - see NOTES TO SELF --- DataLevel edition:
 */

/**
 * Checks for comparing an area/level with the same year
 * - Check if selected area's of interest are not the same
 *
 *  Depends - see NOTES TO SELF --- DataLevel edition:
 */

/**
 * Count total votes for a party from its members -- exclude uncounted votes and rejected votes when they are in the available data
 * @return total votes per party
 */
}