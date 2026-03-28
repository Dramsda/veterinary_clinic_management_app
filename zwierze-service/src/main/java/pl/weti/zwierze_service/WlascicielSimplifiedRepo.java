package pl.weti.zwierze_service;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface WlascicielSimplifiedRepo extends JpaRepository<WlascicielSimplified, UUID> {
}
