package de.hmapp.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import de.hmapp.model.ReportRecord;
import java.util.List;
public interface ReportRepo extends JpaRepository<ReportRecord, Long> {
  List<ReportRecord> findByMonth(String month);
}
