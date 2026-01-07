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
            when(reportRepository.save(any(Report.class)))
                    .thenAnswer(invocation -> invocation.getArgument(0));

            // Act
            Report result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            // Assert
            assertNotNull(result);
            assertEquals(comment, result.getComment());
            assertEquals(user, result.getUser());
            assertEquals("Inappropriate comment", result.getReportContent());
            assertEquals(SPAM, result.getReportReason());

            verify(reportRepository, times(1)).save(any(Report.class));
        }


        @Test
        @DisplayName("Should return null when comment does not exist")
        void shouldFailWhenCommentNotFound() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);

            when(commentRepository.getCommentByCommentId(1)).thenReturn(null);

            Report result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertNull(result);
            verify(reportRepository, never()).save(any());
        }


        @Test
        @DisplayName("Should return null when user does not exist")
        void shouldFailWhenUserNotFound() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);

            Comment comment = new Comment();
            comment.setCommentId(1);

            when(commentRepository.getCommentByCommentId(1)).thenReturn(comment);
            when(userRepository.findByUsername("TestUser")).thenReturn(null);

            Report result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertNull(result);
            verify(reportRepository, never()).save(any());
        }

        @Test
        @DisplayName("Should return null when exception occurs")
        void shouldHandleException() {
            NewReportDto dto = new NewReportDto();
            dto.setCommentId(1);

            when(commentRepository.getCommentByCommentId(1))
                    .thenThrow(new RuntimeException("DB error"));

            Report result = reportService.saveReport(dto, dto.getCommentId(), "TestUser");

            assertNull(result);
            verify(reportRepository, never()).save(any());
        }

    }
}
