package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.api.ConstituencyController;
import nl.hva.ict.sm3.backend.Dto.record.ConstituencyRecord;
import nl.hva.ict.sm3.backend.service.ConstituencyService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(ConstituencyController.class)
class ConstituencyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ConstituencyService constituencyService;

    private ConstituencyRecord record;
//    private ConstituencyRecord record2;

    @BeforeEach
    void setUp() {

        record = new ConstituencyRecord(1L, "VVD", 1000, "Haarlem");
//        record2 = new ConstituencyRecord()

    }

    @Test
    void getAll_ShouldReturnList() throws Exception {

        // Arrange
        when(constituencyService.getAllConstituencyRecords())
                .thenReturn(List.of(record));

        // Act and Assert
        mockMvc.perform(get("/api/constituencies")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].partyName").value("VVD"))
                .andExpect(jsonPath("$[0].votes").value(1000));


        verify(constituencyService, times(1)).getAllConstituencyRecords();
    }

    @Test
    void getAll_ShouldReturnEmptyList() throws Exception {
        // Arrange
        when(constituencyService.getAllConstituencyRecords()).thenReturn(List.of());

        // Act & Assert
        mockMvc.perform(get("/api/constituencies")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                        .andExpect(jsonPath("$").isEmpty());

        verify(constituencyService, times(1)).getAllConstituencyRecords();




    }


    @Test
    void getByElectionId_ShouldReturnList() throws Exception {
        // Arrange
        when(constituencyService.getConstituencyRecordsByElection("TK2023")).thenReturn(List.of(record));

        // Act & Assert
        mockMvc.perform(get("/api/constituencies/TK2023")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                        .andExpect(jsonPath("$[0].partyName").value("VVD"))
                        .andExpect(jsonPath("$[0].votes").value(1000))
                        .andExpect(jsonPath("$[0].contestName").value("Haarlem"));

                verify(constituencyService, times(1)).getConstituencyRecordsByElection("TK2023");

    }

    @Test
    void getByElectionId_ShouldReturnEmptyList() throws Exception {

        // Arrange
        when(constituencyService.getConstituencyRecordsByElection("TK2023")).thenReturn(List.of());

        // Act & Assert
        mockMvc.perform(get("/api/constituencies/TK2023")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty())
                .andExpect(jsonPath("$").isArray());

        verify(constituencyService, times(1)).getConstituencyRecordsByElection("TK2023");
    }

    @Test
    void getByElectionIdAndContestName_ShouldReturnList() throws Exception {
        // Arrange
        when(constituencyService.getConstituencyRecordsByContest("TK2023","Haarlem")).thenReturn(List.of(record));

        //Act & Assert
        mockMvc.perform(get("/api/constituencies/TK2023/contestName")
                        .param("contestName", "Haarlem")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].partyName").value("VVD"))
                .andExpect(jsonPath("$[0].votes").value(1000))
                .andExpect(jsonPath("$[0].contestName").value("Haarlem"));

        verify(constituencyService,times(1)).getConstituencyRecordsByContest("TK2023","Haarlem");
    }


    @Test
    void getByElectionIdAndContestName_ShouldReturnEmptyList() throws Exception {
        // Arrange
        when(constituencyService.getConstituencyRecordsByContest("TK2023","Haarlem")).thenReturn(List.of());

        //Act & Assert
        mockMvc.perform(get("/api/constituencies/TK2023/contestName")
        .param("contestName", "Haarlem")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());

        verify(constituencyService,times(1)).getConstituencyRecordsByContest("TK2023", "Haarlem");
    }
}
