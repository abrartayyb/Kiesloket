package com.example.electionsbackend.controllerTests;

import com.example.electionsbackend.controller.ReportController;
import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.model.Report;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.service.serviceInterface.IReportService;
import com.example.electionsbackend.util.AuthenticationUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static com.example.electionsbackend.model.ReportReason.SPAM;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("ReportController Unit Tests")
class ReportControllerTest {

    @Mock
    private AuthenticationUtils authenticationUtils;

    @Mock
    private IReportService reportService;

    @InjectMocks
    private ReportController reportController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Nested
    @DisplayName("Create Report Endpoint Tests")
    class CreateReportTests {

        @Test
        @DisplayName("Should return 201 when report is created successfully")
        void shouldReturn201WhenReportSaved() {
            // Arrange
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Offensive content");
            dto.setReportReason(SPAM);

            User mockUser = new User();
            mockUser.setUsername("TestUser");

            Report mockReport = new Report();
            mockReport.setReportContent(dto.getReportContent());
            mockReport.setReportReason(dto.getReportReason());
            mockReport.setUser(mockUser);

            // Mock authentication
            AuthenticationUtils.AuthenticationResult authResult = mock(AuthenticationUtils.AuthenticationResult.class);
            when(authResult.isAuthenticated()).thenReturn(true);
            when(authResult.getUser()).thenReturn(mockUser);
            when(authenticationUtils.authenticateUser("validToken")).thenReturn(authResult);

            // Mock reportService
            when(reportService.saveReport(dto, dto.getCommentId(), "TestUser")).thenReturn(mockReport);

            // Act
            ResponseEntity<Report> response = reportController.createReport(dto, "validToken");

            // Assert
            assertEquals(201, response.getStatusCodeValue());
            assertEquals(mockReport, response.getBody());
        }

        @Test
        @DisplayName("Should return 400 when report fails to save")
        void shouldReturn400WhenReportFails() {
            // Arrange
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Offensive content");
            dto.setReportReason(SPAM);

            User mockUser = new User();
            mockUser.setUsername("TestUser");

            AuthenticationUtils.AuthenticationResult authResult = mock(AuthenticationUtils.AuthenticationResult.class);
            when(authResult.isAuthenticated()).thenReturn(true);
            when(authResult.getUser()).thenReturn(mockUser);
            when(authenticationUtils.authenticateUser("validToken")).thenReturn(authResult);

            // Service returns null to simulate failure
            when(reportService.saveReport(dto, dto.getCommentId(), "TestUser")).thenReturn(null);

            // Act
            ResponseEntity<Report> response = reportController.createReport(dto, "validToken");

            // Assert
            assertEquals(400, response.getStatusCodeValue());
            assertNull(response.getBody());
        }

        @Test
        @DisplayName("Should return 401 when token is invalid")
        void shouldReturnUnauthorizedWhenTokenInvalid() {
            // Arrange
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Offensive content");
            dto.setReportReason(SPAM);

            AuthenticationUtils.AuthenticationResult authResult = mock(AuthenticationUtils.AuthenticationResult.class);
            when(authResult.isAuthenticated()).thenReturn(false);
            when(authResult.getErrorResponse()).thenReturn(ResponseEntity.status(401).build());

            when(authenticationUtils.authenticateUser("invalidToken")).thenReturn(authResult);

            // Act
            ResponseEntity<Report> response = reportController.createReport(dto, "invalidToken");

            // Assert
            assertEquals(401, response.getStatusCodeValue());
            assertNull(response.getBody());
        }
    }
}
