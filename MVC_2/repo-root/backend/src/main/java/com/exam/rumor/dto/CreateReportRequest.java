package com.exam.rumor.dto;

import com.exam.rumor.model.enums.ReportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateReportRequest {
  @NotBlank
  private String reporterUserId;

  @NotNull
  private ReportType type;

  public String getReporterUserId() { return reporterUserId; }
  public void setReporterUserId(String reporterUserId) { this.reporterUserId = reporterUserId; }

  public ReportType getType() { return type; }
  public void setType(ReportType type) { this.type = type; }
}
