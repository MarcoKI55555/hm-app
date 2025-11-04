package de.hmapp.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import de.hmapp.model.PublicLink;
import java.util.Optional;
public interface PublicLinkRepo extends JpaRepository<PublicLink, Long> {
  Optional<PublicLink> findByToken(String token);
}
