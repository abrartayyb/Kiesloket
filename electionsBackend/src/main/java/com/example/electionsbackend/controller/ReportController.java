package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.model.Report;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.repository.ReportRepository;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import com.example.electionsbackend.service.serviceInterface.IReportService;
import com.example.electionsbackend.util.AuthenticationUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ReportController {

    private final AuthenticationUtils authenticationUtils;
    private final ReportRepository reportRepository;
    private final IReportService reportService;

    @Autowired
    public ReportController(AuthenticationUtils authenticationUtils,
                          ReportRepository reportRepository,
                          IReportService reportService) {
        this.authenticationUtils = authenticationUtils;
        this.reportRepository = reportRepository;
        this.reportService = reportService;
    }

    /**
     * Creates a report
     *
     * @return success
     */
    @PostMapping("/reports")
    public ResponseEntity<Report> createReport(
            @Valid @RequestBody NewReportDto dto,
            @RequestHeader("Authorization") String token) {

        AuthenticationUtils.AuthenticationResult authResult =
                authenticationUtils.authenticateUser(token);

        if (!authResult.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }

        User user = authResult.getUser();

        Report report = reportService.saveReport(
                dto,
                dto.getCommentId(),
                user.getUsername()
        );

        if (report == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity
                .status(201)
                .body(report);
    }
}
