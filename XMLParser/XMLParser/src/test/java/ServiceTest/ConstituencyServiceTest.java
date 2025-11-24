package ServiceTest;

import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ConstituencyServiceTest {

    @Mock
    private ConstituencyVotesRepository conRepo; // mocked dependency

    @Spy
    @InjectMocks
    private ConstituencyService constituencyService; // class under test

    private ConstituencyVotes vote1;
    private ConstituencyVotes vote2;

    @BeforeEach
    void setup() {
        vote1 = new ConstituencyVotes();
        vote1.setContestName("Amsterdam");
        vote1.setRegisteredName("VVD");
        vote1.setVotes(100);

        vote2 = new ConstituencyVotes();
        vote2.setContestName("Amsterdam");
        vote2.setRegisteredName("PVV");
        vote2.setVotes(90);
    }

    // HAPPY PATH FOR METHOD:
    @Test
    void getAllConstituencies_shouldReturnList() {
        // Arrange
        when(conRepo.findAll()).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getAllConstituencies();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(conRepo, times(1)).findAll();
    }

    // UNHAPPY PATH FOR METHOD:
    @Test
    void getAllConstituencies_shouldReturnEmptyList() {
        // Arrange
        when(conRepo.findAll()).thenReturn(List.of());

        // Act
        var result = constituencyService.getAllConstituencies();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conRepo,times(1)).findAll();
    }

    // HAPPY PATH FOR METHOD:
    @Test
    void getByElection_shouldReturnList() {

        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getByElection("TK2023");

        //Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("VVD", result.getFirst().getRegisteredName());
        verify(conRepo, times(1)).findAllByElection_Id("TK2023");

    }

    // UNHAPPY PATH FOR METHOD:
    @Test
    void getByElection_shouldReturnEmptyList() {

        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of());

        // Act
        var result =  constituencyService.getByElection("TK2023");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conRepo, times(1)).findAllByElection_Id("TK2023");

    }

    //HAPPY PATH FOR METHOD:
    @Test
    void getByContestName_shouldReturnList() {
        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam")).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getByContestName("TK2023","Amsterdam");

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("VVD", result.getFirst().getRegisteredName());
        verify(conRepo, times(1)).findAllByElection_IdAndContestName("TK2023","Amsterdam");
    }

    // UNHAPPY PATH FOR METHOD:
    @Test
    void getByContestName_shouldReturnEmptyList() {
        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam")).thenReturn(List.of());

        // Act
        var result = constituencyService.getByContestName("TK2023","Amsterdam");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conRepo, times(1)).findAllByElection_IdAndContestName("TK2023","Amsterdam");
    }


    // HAPPY PATH FOR METHOD:
    @Test
    void getTopParties_shouldReturnTopThreeSortedByVotes(){
        // Arrange
        ConstituencyVotes a = new ConstituencyVotes();
        a.setContestName("Amsterdam");
        a.setRegisteredName("PVV");
        a.setVotes(333);

        ConstituencyVotes b = new ConstituencyVotes();
        b.setContestName("Amsterdam");
        b.setRegisteredName("VVD");
        b.setVotes(222);

        ConstituencyVotes c = new ConstituencyVotes();
        c.setContestName("Amsterdam");
        c.setRegisteredName("D66");
        c.setVotes(111);

        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of(a,b,c));

        when(conRepo.findAllByElection_IdAndContestName("TK2023","Amsterdam")).thenReturn(List.of(a,b,c));

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.containsKey("Amsterdam"));
        assertEquals(3, result.get("Amsterdam").size());

        assertEquals("PVV", result.get("Amsterdam").get(0).registeredName());
        assertEquals("VVD", result.get("Amsterdam").get(1).registeredName());
        assertEquals("D66", result.get("Amsterdam").get(2).registeredName());

        verify(conRepo).findAllByElection_Id("TK2023");
        verify(conRepo).findAllByElection_IdAndContestName("TK2023","Amsterdam");

    }

    //UNHAPPY PATH FOR METHOD:
    @Test
    void getTopParties_shouldReturnEmptyList_whenExceptionThrown() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenThrow(new RuntimeException("DB ERROR"));

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conRepo,times(1)).findAllByElection_Id("TK2023");
    }

    // HAPPY PATH FOR METHOD:
    @Test
    void getAllTopThree_shouldReturnMapWithTopThreeForEachContest(){
        // Arrange
        ConstituencyVotes a = new ConstituencyVotes();
        a.setContestName("Amsterdam");

        ConstituencyVotes b = new ConstituencyVotes();
        b.setContestName("Haarlem");

        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of(a,b));

        doReturn(List.of(
                new HomePartyRecord("PVV", 300,"Amsterdam"),
                new HomePartyRecord("D66", 200,"Amsterdam"),
                new HomePartyRecord("VVD", 100,"Amsterdam")
                )).when(constituencyService).getTopParties("TK2023","Amsterdam");

        doReturn(List.of(
                new HomePartyRecord("GL", 300,"Haarlem"),
                new HomePartyRecord("SP", 100,"Haarlem")
        )).when(constituencyService).getTopParties("TK2023","Haarlem");

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.containsKey("Amsterdam"));
        assertTrue(result.containsKey("Haarlem"));

    }

    //UNHAPPY PATH FOR METHOD:
    @Test
    void getAllTopThree_shouldReturnEmptyMap_whenNoVotesFound() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of());

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(conRepo,times(1)).findAllByElection_Id("TK2023");
    }



}
