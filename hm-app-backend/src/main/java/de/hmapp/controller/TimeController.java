package de.hmapp.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import de.hmapp.repo.TimeEntryRepo;
import de.hmapp.model.TimeEntry;
import java.util.List;
import java.time.OffsetDateTime;

@RestController @RequestMapping("/api/time") @RequiredArgsConstructor
public class TimeController {
  private final TimeEntryRepo timeRepo;

  @PostMapping("/create")
  public TimeEntry create(@RequestBody TimeEntry t){ return timeRepo.save(t); }

  @GetMapping("/user/{userId}/between")
  public List<TimeEntry> between(@PathVariable Long userId, @RequestParam String from, @RequestParam String to){
    return timeRepo.findByUserIdAndStartDatetimeBetween(userId, OffsetDateTime.parse(from), OffsetDateTime.parse(to));
  }
}
