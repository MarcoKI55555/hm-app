package de.hmapp.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import de.hmapp.model.TimeEntry;
import java.time.OffsetDateTime;
import java.util.List;
public interface TimeEntryRepo extends JpaRepository<TimeEntry, Long> {
  List<TimeEntry> findByUserIdAndStartDatetimeBetween(Long userId, OffsetDateTime from, OffsetDateTime to);
}
