package pl.weti.zwierze_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface ZwierzeRepo extends JpaRepository<Zwierze, UUID> {
    List<Zwierze> findByWlascicielId(UUID wlascicielId);

}