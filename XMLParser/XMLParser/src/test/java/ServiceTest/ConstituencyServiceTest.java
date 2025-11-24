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

    // HAPPY PATH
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

    // EMPTY LIST CASE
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

    // HAPPY PATH
    @Test
    void getByElection_shouldReturnList() {

        // Arrange
        when(conRepo.findAllByElection_Id("TK2023")).thenReturn(List.of(vote1, vote2));

        // Act
        var result = constituencyService.getByElection("TK2023");

        //Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("VVD", result.get(0).getRegisteredName());
        verify(conRepo, times(1)).findAllByElection_Id("TK2023");

    }

    // EMPTY LIST CASE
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

    // EXCEPTION CASE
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





}
