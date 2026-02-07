package com.exam.rumor.repository;

import com.exam.rumor.model.Rumour;
import com.exam.rumor.model.enums.RumourStatus;
import com.exam.rumor.model.enums.VerificationResult;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RumourRepository extends MongoRepository<Rumour, String> {
  List<Rumour> findAllByOrderByReportCountDesc();
  List<Rumour> findByStatus(RumourStatus status);
  List<Rumour> findByVerificationResultIn(List<VerificationResult> results);
}
