package com.example.electionsbackend.serviceTests;

import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.model.Report;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.repository.ReportRepository;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceImplementation.ReportServiceImpl;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static com.example.electionsbackend.model.ReportReason.SPAM;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("ReportServiceImpl Unit Tests")
class ReportServiceImplTest {

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserServiceInterface userServiceInterface;

    @InjectMocks
    private ReportServiceImpl reportService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Nested
    @DisplayName("Save Report Tests")
    class SaveReportTests {

        @Test
        @DisplayName("Should save report successfully when comment and user exist")
        void shouldSaveReportSuccessfully() {
            // Arrange
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Inappropriate comment");
            dto.setReportReason(SPAM);

            Comment comment = new Comment();
            comment.setCommentId(1);

            User user = new User();
            user.setUsername("TestUser");

            when(commentRepository.getCommentByCommentId(1)).thenReturn(comment);
            when(userRepository.findByUsername("TestUser")).thenReturn(user);

            // Act
            boolean result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            // Assert
            assertTrue(result);
            verify(reportRepository, times(1)).save(any(Report.class));
        }

        @Test
        @DisplayName("Should fail to save report when comment does not exist")
        void shouldFailWhenCommentNotFound() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Inappropriate comment");
            dto.setReportReason(SPAM);

            when(commentRepository.getCommentByCommentId(1)).thenReturn(null);

            boolean result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertFalse(result);
            verify(reportRepository, never()).save(any());
        }

        @Test
        @DisplayName("Should fail to save report when user does not exist")
        void shouldFailWhenUserNotFound() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Inappropriate comment");
            dto.setReportReason(SPAM);

            Comment comment = new Comment();
            comment.setCommentId(1);

            when(commentRepository.getCommentByCommentId(1)).thenReturn(comment);
            when(userRepository.findByUsername("TestUser")).thenReturn(null);

            boolean result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertFalse(result);
            verify(reportRepository, never()).save(any());
        }

        @Test
        @DisplayName("Should handle exceptions and return false")
        void shouldHandleException() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);
            dto.setReportContent("Inappropriate comment");
            dto.setReportReason(SPAM);

            when(commentRepository.getCommentByCommentId(1)).thenThrow(new RuntimeException("DB error"));

            boolean result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertFalse(result);
            verify(reportRepository, never()).save(any());
        }
    }
}
