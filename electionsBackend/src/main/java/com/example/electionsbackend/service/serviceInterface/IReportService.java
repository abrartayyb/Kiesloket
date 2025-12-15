package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.NewReportDto;
import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.model.Report;

import java.util.List;

/**
 * Interface declaring abstract methods for the report service
 *
 * @Author Michel Bos
 */
public interface IReportService {
    public boolean saveReport(NewReportDto reportDto, Integer commentId, String username );
    public List<Report> getAllReports();
    public NewReportDto getPostById(int reportId);
}
