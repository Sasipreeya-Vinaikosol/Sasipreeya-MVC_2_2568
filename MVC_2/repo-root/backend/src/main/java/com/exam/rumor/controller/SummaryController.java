package com.exam.rumor.controller;

import com.exam.rumor.dto.SummaryResponse;
import com.exam.rumor.service.RumourService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {

  private final RumourService rumourService;

  public SummaryController(RumourService rumourService) {
    this.rumourService = rumourService;
  }

  @GetMapping
  public SummaryResponse getSummary() {
    return rumourService.getSummary();
  }
}
