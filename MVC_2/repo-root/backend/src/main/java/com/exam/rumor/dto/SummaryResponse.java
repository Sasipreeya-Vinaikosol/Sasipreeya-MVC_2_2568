package com.exam.rumor.dto;

import com.exam.rumor.model.Rumour;
import java.util.List;

public class SummaryResponse {
  private List<Rumour> panicRumours;
  private List<Rumour> verifiedTrue;
  private List<Rumour> verifiedFalse;

  public SummaryResponse(List<Rumour> panicRumours, List<Rumour> verifiedTrue, List<Rumour> verifiedFalse) {
    this.panicRumours = panicRumours;
    this.verifiedTrue = verifiedTrue;
    this.verifiedFalse = verifiedFalse;
  }

  public List<Rumour> getPanicRumours() { return panicRumours; }
  public List<Rumour> getVerifiedTrue() { return verifiedTrue; }
  public List<Rumour> getVerifiedFalse() { return verifiedFalse; }
}
