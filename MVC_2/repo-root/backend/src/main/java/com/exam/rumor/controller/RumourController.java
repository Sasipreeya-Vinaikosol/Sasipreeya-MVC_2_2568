@RestController
@RequestMapping("/api/rumours")
public class RumourController {

  private final RumourService rumourService;

  public RumourController(RumourService rumourService) {
    this.rumourService = rumourService;
  }

  @GetMapping("/{id}")
  public Rumour get(@PathVariable String id) {
    return rumourService.getById(id);
  }

  @PostMapping("/{id}/reports")
  public Rumour createReport(@PathVariable String id, @RequestBody CreateReportRequest req) {
    return rumourService.createReport(id, req.getReporterId(), req.getReportType());
  }

  @PostMapping("/{id}/verify")
  public Rumour verify(@PathVariable String id, @RequestBody VerifyRumourRequest req) {
    return rumourService.verifyRumour(id, req.getCheckerId(), req.getResult());
  }
}
