package ServiceTest;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ConstituencyServiceTest {

    @Mock
    private ConstituencyVotesRepository conRepo; // mocked dependency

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

    // EMPTY LIST CASE FOR METHOD:
    @Test
    void getAllConstituency_shouldReturnEmptyList() {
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

    // EMPTY LIST CASE FOR METHOD:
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

    // EXCEPTION CASE FOR METHOD:
    @Test
    void getByElection_shouldReturnEmptyList_whenExceptionThrown() {
        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenThrow(new RuntimeException("DB Error"));

        // Act
        var result = constituencyService.getByElection("TK2023");

        // Assert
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

    // EMPTY LIST CASE FOR METHOD:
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

    // EXCEPTION CASE FOR METHOD:
    @Test
    void getByContestName_shouldReturnEmptyList_whenExceptionThrown() {

        // Arrange
        when(conRepo.findAllByElection_IdAndContestName("TK2023", "Amsterdam")).thenThrow(new RuntimeException("DB Error"));

        // Act
        var result =  constituencyService.getByContestName("TK2023", "Amsterdam");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conRepo, times(1)).findAllByElection_IdAndContestName("TK2023","Amsterdam");

    }




}
