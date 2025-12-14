package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.model.Report;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.repository.ReportRepository;
import com.example.electionsbackend.service.serviceInterface.IReportService;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements IReportService {
    private final ReportRepository reportRepository;
    private final CommentRepository commentRepository;
    private final UserServiceInterface userServiceInterface;

    @Autowired
    private ReportRepository repo;

    public ReportServiceImpl(ReportRepository reportRepository, CommentRepository commentRepository, UserServiceInterface userServiceInterface) {
        this.reportRepository = reportRepository;
        this.commentRepository = commentRepository;
        this.userServiceInterface = userServiceInterface;
    }

    @Override
    public boolean saveReport(NewReportDto reportDto) {
        return false;
    }

    @Override
    public List<Report> getAllReports() {
        return List.of();
    }

    @Override
    public NewReportDto getPostById(int reportId) {
        return null;
    }
}