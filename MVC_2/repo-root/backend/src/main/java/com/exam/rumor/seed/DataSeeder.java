package com.exam.rumor.seed;

import com.exam.rumor.dto.CreateReportRequest;
import com.exam.rumor.dto.VerifyRumourRequest;
import com.exam.rumor.model.Rumour;
import com.exam.rumor.model.User;
import com.exam.rumor.model.enums.ReportType;
import com.exam.rumor.model.enums.UserRole;
import com.exam.rumor.model.enums.VerificationResult;
import com.exam.rumor.repository.RumourRepository;
import com.exam.rumor.repository.UserRepository;
import com.exam.rumor.service.RumourService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

  private final UserRepository userRepo;
  private final RumourRepository rumourRepo;
  private final RumourService rumourService;

  public DataSeeder(UserRepository userRepo, RumourRepository rumourRepo, RumourService rumourService) {
    this.userRepo = userRepo;
    this.rumourRepo = rumourRepo;
    this.rumourService = rumourService;
  }

  @Override
  public void run(String... args) {
    if (userRepo.count() > 0 || rumourRepo.count() > 0) return;

    // 10 users
    List<User> users = List.of(
        new User("U001", "Aon", UserRole.GENERAL),
        new User("U002", "Bee", UserRole.GENERAL),
        new User("U003", "Chai", UserRole.GENERAL),
        new User("U004", "Dao", UserRole.GENERAL),
        new User("U005", "Eak", UserRole.GENERAL),
        new User("U006", "Fon", UserRole.GENERAL),
        new User("U007", "Game", UserRole.GENERAL),
        new User("U008", "Hana", UserRole.GENERAL),
        new User("U009", "Inspector-I", UserRole.CHECKER),
        new User("U010", "Inspector-J", UserRole.CHECKER)
    );
    userRepo.saveAll(users);

    // 8 rumours (8-digit id not starting with 0)
    List<Rumour> rumours = List.of(
        new Rumour("10000001", "น้ำประปาปนเปื้อนสารพิษ", "Facebook", Instant.now().minusSeconds(86400), 0.35),
        new Rumour("10000002", "มีแผ่นดินไหวใหญ่คืนนี้", "X", Instant.now().minusSeconds(70000), 0.20),
        new Rumour("10000003", "ธนาคารจะปิดพรุ่งนี้", "LINE", Instant.now().minusSeconds(60000), 0.40),
        new Rumour("10000004", "วัคซีนทำให้เป็นหมัน", "TikTok", Instant.now().minusSeconds(50000), 0.15),
        new Rumour("10000005", "น้ำมันจะขึ้นราคา 10 บาท", "Facebook", Instant.now().minusSeconds(40000), 0.55),
        new Rumour("10000006", "โรงเรียนหยุดกะทันหัน", "Instagram", Instant.now().minusSeconds(30000), 0.50),
        new Rumour("10000007", "มีไฟไหม้โรงงานใกล้เมือง", "X", Instant.now().minusSeconds(20000), 0.60),
        new Rumour("10000008", "แจกเงินด่วน แค่กรอกข้อมูล", "SMS", Instant.now().minusSeconds(10000), 0.10)
    );
    rumourRepo.saveAll(rumours);

    // ทำให้บางข่าวเข้า panic (threshold default=3)
    report("10000001", "U001", ReportType.FALSE_INFO);
    report("10000001", "U002", ReportType.FALSE_INFO);
    report("10000001", "U003", ReportType.INCITEMENT); // => panic

    report("10000002", "U004", ReportType.DISTORTION);
    report("10000002", "U005", ReportType.INCITEMENT);
    report("10000002", "U006", ReportType.INCITEMENT); // => panic

    // ข่าวที่ไม่ panic (แค่ 1-2 report)
    report("10000003", "U007", ReportType.DISTORTION);
    report("10000004", "U008", ReportType.FALSE_INFO);

    // verify ข่าวบางอัน แล้วจะรายงานเพิ่มไม่ได้
    verify("10000003", "U009", VerificationResult.TRUE_INFO);
    verify("10000008", "U010", VerificationResult.FALSE_INFO);
  }

  private void report(String rumourId, String userId, ReportType type) {
    CreateReportRequest req = new CreateReportRequest();
    req.setReporterUserId(userId);
    req.setType(type);
    rumourService.createReport(rumourId, req);
  }

  private void verify(String rumourId, String checkerId, VerificationResult result) {
    VerifyRumourRequest req = new VerifyRumourRequest();
    req.setCheckerUserId(checkerId);
    req.setResult(result);
    rumourService.verifyRumour(rumourId, req);
  }
}
