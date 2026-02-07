package com.exam.rumor.repository;

import com.exam.rumor.model.Report;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReportRepository extends MongoRepository<Report, String> {
  boolean existsByReporterUserIdAndRumourId(String reporterUserId, String rumourId);
  long countByRumourId(String rumourId);
  List<Report> findByRumourIdOrderByReportedAtDesc(String rumourId);
}

public interface ReportRepository extends MongoRepository<Report, String> {
  boolean existsByRumourIdAndReporterId(String rumourId, String reporterId);
  long countByRumourId(String rumourId);
}
