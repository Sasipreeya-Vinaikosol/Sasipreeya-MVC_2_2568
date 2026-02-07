@Service
public class RumourService {

  private static final int PANIC_THRESHOLD = 3; // “ค่าที่กำหนด” ตั้งเองได้

  private final RumourRepository rumourRepo;
  private final ReportRepository reportRepo;
  private final UserRepository userRepo;

  public RumourService(RumourRepository rumourRepo, ReportRepository reportRepo, UserRepository userRepo) {
    this.rumourRepo = rumourRepo;
    this.reportRepo = reportRepo;
    this.userRepo = userRepo;
  }

  public Rumour getById(String id) {
    return rumourRepo.findById(id).orElseThrow(() -> new NotFoundException("rumour not found"));
  }

  public Rumour createReport(String rumourId, String reporterId, ReportType type) {
    Rumour rumour = getById(rumourId);

    // rule: verifiedแล้วห้ามรายงานเพิ่ม
    if (rumour.getVerificationResult() != null && rumour.getVerificationResult() != VerificationResult.UNVERIFIED) {
      throw new ConflictException("rumour already verified; cannot report");
    }

    // rule: user คนเดิมรายงานซ้ำไม่ได้
    if (reportRepo.existsByRumourIdAndReporterId(rumourId, reporterId)) {
      throw new ConflictException("duplicate report by same user");
    }

    Report r = new Report();
    r.setRumourId(rumourId);
    r.setReporterId(reporterId);
    r.setReportedAt(Instant.now());
    r.setReportType(type);
    reportRepo.save(r);

    long cnt = reportRepo.countByRumourId(rumourId);
    rumour.setReportCount((int) cnt);

    // rule: เกิน threshold → panic
    if (cnt > PANIC_THRESHOLD) {
      rumour.setStatus(RumourStatus.PANIC);
    }

    return rumourRepo.save(rumour);
  }

  public Rumour verifyRumour(String rumourId, String checkerId, VerificationResult result) {
    User checker = userRepo.findById(checkerId).orElseThrow(() -> new NotFoundException("checker not found"));
    if (checker.getRole() != UserRole.CHECKER) {
      throw new ConflictException("only CHECKER can verify");
    }

    Rumour rumour = getById(rumourId);
    rumour.setVerificationResult(result);
    rumour.setVerifiedBy(checkerId);
    rumour.setVerifiedAt(Instant.now());
    return rumourRepo.save(rumour);
  }
}
