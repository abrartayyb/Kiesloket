package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.model.Election;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ConstituencyVotesRepository extends JpaRepository<ConstituencyVotes, Long> {
List<ConstituencyVotes> findAllByElection_Id(String electionId);
//List<ConstituencyVotes> findAllByContestName(String contestName, String electionId);
List<ConstituencyVotes> findAllByElection_IdAndContestName(String electionId, String contestName);

}
