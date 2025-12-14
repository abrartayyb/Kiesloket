package com.example.electionsbackend.controller;

import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.repository.ReportRepository;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import com.example.electionsbackend.service.serviceInterface.IReportService;
import com.example.electionsbackend.util.AuthenticationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
