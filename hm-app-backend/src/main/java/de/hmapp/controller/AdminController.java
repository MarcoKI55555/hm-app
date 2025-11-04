package de.hmapp.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import de.hmapp.repo.LiegenschaftRepo;
import de.hmapp.model.Liegenschaft;

@RestController @RequestMapping("/api/admin") @RequiredArgsConstructor
public class AdminController {
  private final LiegenschaftRepo liegRepo;

  @PostMapping("/liegenschaft")
  public Liegenschaft create(@RequestBody Liegenschaft l){ return liegRepo.save(l); }
}
