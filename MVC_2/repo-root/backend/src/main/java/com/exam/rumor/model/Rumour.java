package com.exam.rumor.model;

import com.exam.rumor.model.enums.RumourStatus;
import com.exam.rumor.model.enums.VerificationResult;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.Instant;

@Document(collection = "rumours")
public class Rumour {

  @Id
  @Pattern(regexp = "^[1-9][0-9]{7}$", message = "rumour id must be 8 digits and not start with 0")
  private String id; // รหัสข่าวลือ 8 หลัก ไม่ขึ้นต้นด้วย 0 :contentReference[oaicite:5]{index=5}

  @NotBlank
  private String topic; // หัวข้อข่าว

  @NotBlank
  private String source; // แหล่งที่มา

  private Instant createdAt;

  private double credibilityScore;

  private RumourStatus status;

  // เพื่อเรียง “ความร้อนแรง/จำนวนรายงาน” ง่าย ๆ
  private int reportCount;

  private VerificationResult verificationResult;
  private String verifiedByUserId;
  private Instant verifiedAt;

  public Rumour() {}

  public Rumour(String id, String topic, String source, Instant createdAt, double credibilityScore) {
    this.id = id;
    this.topic = topic;
    this.source = source;
    this.createdAt = createdAt;
    this.credibilityScore = credibilityScore;
    this.status = RumourStatus.NORMAL;
    this.reportCount = 0;
    this.verificationResult = VerificationResult.UNVERIFIED;
  }

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public String getTopic() { return topic; }
  public void setTopic(String topic) { this.topic = topic; }

  public String getSource() { return source; }
  public void setSource(String source) { this.source = source; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

  public double getCredibilityScore() { return credibilityScore; }
  public void setCredibilityScore(double credibilityScore) { this.credibilityScore = credibilityScore; }

  public RumourStatus getStatus() { return status; }
  public void setStatus(RumourStatus status) { this.status = status; }

  public int getReportCount() { return reportCount; }
  public void setReportCount(int reportCount) { this.reportCount = reportCount; }

  public VerificationResult getVerificationResult() { return verificationResult; }
  public void setVerificationResult(VerificationResult verificationResult) { this.verificationResult = verificationResult; }

  public String getVerifiedByUserId() { return verifiedByUserId; }
  public void setVerifiedByUserId(String verifiedByUserId) { this.verifiedByUserId = verifiedByUserId; }

  public Instant getVerifiedAt() { return verifiedAt; }
  public void setVerifiedAt(Instant verifiedAt) { this.verifiedAt = verifiedAt; }
}
