package de.hmapp.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import de.hmapp.repo.ReportRepo;
import de.hmapp.model.ReportRecord;
import java.util.List;

@RestController @RequestMapping("/api/reports") @RequiredArgsConstructor
public class ReportController {
  private final ReportRepo repo;
  @GetMapping("/all") public List<ReportRecord> all(){ return repo.findAll(); }
}
