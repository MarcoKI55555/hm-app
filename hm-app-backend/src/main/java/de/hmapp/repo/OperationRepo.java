package de.hmapp.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import de.hmapp.model.Operation;
import java.util.List;
public interface OperationRepo extends JpaRepository<Operation, Long> {
  List<Operation> findByLiegenschaftIdOrderByCreatedAtDesc(Long liegId);
}
