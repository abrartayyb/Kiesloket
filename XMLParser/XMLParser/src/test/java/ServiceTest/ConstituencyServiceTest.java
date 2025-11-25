package ServiceTest;

import nl.hva.ict.sm3.backend.Dto.record.ConstituencyRecord;
import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
import nl.hva.ict.sm3.backend.model.Constituency;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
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
    private ConstituencyVotesRepository conRepo;

    @Spy
    @InjectMocks
    private ConstituencyService constituencyService;

    private ConstituencyVotes vote1;
    private ConstituencyVotes vote2;
    private ConstituencyVotes firstElection;
    private ConstituencyVotes secondElection;
    private ConstituencyVotes thirdElection;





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

        firstElection = new ConstituencyVotes();
        firstElection.setContestName("Amsterdam");
        firstElection.setRegisteredName("PVV");
        firstElection.setVotes(100);

        secondElection = new ConstituencyVotes();
        secondElection.setContestName("Amsterdam");
        secondElection.setRegisteredName("VVD");
        secondElection.setVotes(90);

        thirdElection = new ConstituencyVotes();
        thirdElection.setContestName("Amsterdam");
        thirdElection.setRegisteredName("D66");
        thirdElection.setVotes(80);
    }

    // TEST: getAllConstituencyRecords()

    @Test
    void getAllConstituencyRecords_shouldReturnDTOList() {
        // Arrange
        when(conRepo.findAll()).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getAllConstituencyRecords();

        // Assert
        assertEquals(2, result.size());
        assertEquals("VVD", result.get(0).registeredName());
        assertEquals("PVV", result.get(1).registeredName());
        verify(conRepo, times(1)).findAll();
    }

    @Test
    void getAllConstituencyRecords_shouldReturnEmptyList() {
        // Arrange
        when(conRepo.findAll()).thenReturn(List.of());

        // Act
        var result = constituencyService.getAllConstituencyRecords();

        // Assert
        assertTrue(result.isEmpty());
        verify(conRepo, times(1)).findAll();
    }

    // TEST: getConstituencyRecordsByElection()

    @Test
    void getConstituencyRecordsByElection_shouldReturnDTOList() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getConstituencyRecordsByElection("TK2023");

        // Assert
        assertEquals(2, result.size());
        assertEquals("VVD", result.get(0).registeredName());
        verify(conRepo, times(1)).findAllByElection_Id("TK2023");
    }

    @Test
    void getConstituencyRecordsByElection_shouldReturnEmptyList() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of());

        // Act
        var result = constituencyService.getConstituencyRecordsByElection("TK2023");

        // Assert
        assertTrue(result.isEmpty());
        verify(conRepo, times(1)).findAllByElection_Id("TK2023");
    }

    // TEST: getConstituencyRecordsByContest()

    @Test
    void getConstituencyRecordsByContest_shouldReturnDTOList() {
        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam"))
                .thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getConstituencyRecordsByContest("TK2023", "Amsterdam");

        // Assert
        assertEquals(2, result.size());
        assertEquals("VVD", result.get(0).registeredName());
        verify(conRepo, times(1))
                .findAllByElection_IdAndContestName("TK2023", "Amsterdam");
    }

    @Test
    void getConstituencyRecordsByContest_shouldReturnEmptyList() {
        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam"))
                .thenReturn(List.of());

        // Act
        var result = constituencyService.getConstituencyRecordsByContest("TK2023", "Amsterdam");

        // Assert
        assertTrue(result.isEmpty());
        verify(conRepo, times(1))
                .findAllByElection_IdAndContestName("TK2023", "Amsterdam");
    }

    // TEST: getTopParties()

    @Test
    void getTopParties_shouldReturnTopThreeSortedByVotes() {
        // Arrange

        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam"))
                .thenReturn(List.of(firstElection, secondElection, thirdElection));

        // Act
        var result = constituencyService.getTopParties("TK2023", "Amsterdam");

        // Assert
        assertEquals(3, result.size());
        assertEquals("PVV", result.get(0).registeredName());
        assertEquals("VVD", result.get(1).registeredName());
        assertEquals("D66", result.get(2).registeredName());
    }

    @Test
    void getTopParties_shouldReturnEmptyList_whenExceptionThrown() {
        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam"))
                .thenThrow(new RuntimeException("DB ERROR"));

        // Act
        var result = constituencyService.getTopParties("TK2023", "Amsterdam");

        // Assert
        assertTrue(result.isEmpty());
    }

    // TEST: getAllTopThree()

    @Test
    void getAllTopThree_shouldReturnMapWithTopThreeForEachContest() {
        // Arrange
        ConstituencyVotes a = new ConstituencyVotes();
        a.setContestName("Amsterdam");
        ConstituencyVotes b = new ConstituencyVotes();
        b.setContestName("Haarlem");

        when(conRepo.findAllByElection_Id("TK2023"))
                .thenReturn(List.of(a, b));

        doReturn(List.of(
                new HomePartyRecord("PVV", 300, "Amsterdam"),
                new HomePartyRecord("D66", 200, "Amsterdam"),
                new HomePartyRecord("VVD", 100, "Amsterdam")
        )).when(constituencyService).getTopParties("TK2023", "Amsterdam");

        doReturn(List.of(
                new HomePartyRecord("GL", 300, "Haarlem"),
                new HomePartyRecord("SP", 100, "Haarlem")
        )).when(constituencyService).getTopParties("TK2023", "Haarlem");

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.containsKey("Amsterdam"));
        assertTrue(result.containsKey("Haarlem"));
    }

    @Test
    void getAllTopThree_shouldReturnEmptyMap_whenNoVotesFound() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023"))
                .thenReturn(List.of());

        // Act
        var result = constituencyService.getAllTopThree("TK2023");

        // Assert
        assertTrue(result.isEmpty());
    }
}
