package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.model.Report;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.repository.ReportRepository;
import com.example.electionsbackend.repository.UserRepository;
import com.example.electionsbackend.service.serviceInterface.IReportService;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements IReportService {
    private final ReportRepository reportRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final UserServiceInterface userServiceInterface;

    public ReportServiceImpl(ReportRepository reportRepository, UserRepository userRepository, CommentRepository commentRepository, UserServiceInterface userServiceInterface) {
        this.reportRepository = reportRepository;
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.userServiceInterface = userServiceInterface;
    }

    /**
     * Saves report with the following included: commentid, username and report content
     *
     * @param reportDto report content and reason
     * @param commentId to know which comment it's related to
     * @param username to know which user made the report
     * @return success and saves report to the database.
     */
    @Override
    public boolean saveReport(NewReportDto reportDto, Integer commentId, String username) {
        try {
            Comment comment = commentRepository.getCommentByCommentId(commentId);
            if (comment == null) {
                return false;
            }

            User user = userRepository.findByUsername(username);
            if (user == null) {
                return false;
            }

            Report report = new Report();
            report.setComment(comment);
            report.setUser(user);
            report.setReportContent(reportDto.getReportContent());
            report.setReportReason(reportDto.getReportReason());

            reportRepository.save(report);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

}