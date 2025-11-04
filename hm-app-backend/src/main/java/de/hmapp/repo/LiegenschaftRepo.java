package de.hmapp.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import de.hmapp.model.Liegenschaft;
public interface LiegenschaftRepo extends JpaRepository<Liegenschaft, Long> {}
