package pl.weti.wlasciciel_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WlascicielRepo extends JpaRepository<Wlasciciel, UUID> {
}
