package com.exam.rumor.model;

import com.exam.rumor.model.enums.ReportType;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

@Document(collection = "reports")
@CompoundIndex(name = "uniq_reporter_rumour", def = "{'reporterUserId': 1, 'rumourId': 1}", unique = true)
public class Report {

  @Id
  private String id;

  @NotBlank
  private String reporterUserId;

  @NotBlank
  private String rumourId;

  private Instant reportedAt;

  @NotNull
  private ReportType type;

  public Report() {}

  public Report(String reporterUserId, String rumourId, Instant reportedAt, ReportType type) {
    this.reporterUserId = reporterUserId;
    this.rumourId = rumourId;
    this.reportedAt = reportedAt;
    this.type = type;
  }

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public String getReporterUserId() { return reporterUserId; }
  public void setReporterUserId(String reporterUserId) { this.reporterUserId = reporterUserId; }

  public String getRumourId() { return rumourId; }
  public void setRumourId(String rumourId) { this.rumourId = rumourId; }

  public Instant getReportedAt() { return reportedAt; }
  public void setReportedAt(Instant reportedAt) { this.reportedAt = reportedAt; }

  public ReportType getType() { return type; }
  public void setType(ReportType type) { this.type = type; }
}
