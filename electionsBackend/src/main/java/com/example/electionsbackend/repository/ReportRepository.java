package com.example.electionsbackend.repository;


import com.example.electionsbackend.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends  JpaRepository<Report, Integer>{
        Report getReportByReportId(Integer reportId);
    }

