package com.exam.rumor.dto;

import com.exam.rumor.model.enums.VerificationResult;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VerifyRumourRequest {
  @NotBlank
  private String checkerUserId;

  @NotNull
  private VerificationResult result; // TRUE_INFO หรือ FALSE_INFO

  public String getCheckerUserId() { return checkerUserId; }
  public void setCheckerUserId(String checkerUserId) { this.checkerUserId = checkerUserId; }

  public VerificationResult getResult() { return result; }
  public void setResult(VerificationResult result) { this.result = result; }
}
