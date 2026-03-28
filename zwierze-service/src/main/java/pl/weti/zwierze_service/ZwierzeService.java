package pl.weti.zwierze_service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ZwierzeService {

    private final ZwierzeRepo zwierzeRepo;

    public ZwierzeService(ZwierzeRepo zwierzeRepo) {
        this.zwierzeRepo = zwierzeRepo;
    }

    public Zwierze save(Zwierze zwierze) {
        return zwierzeRepo.save(zwierze);
    }

    public List<Zwierze> findAll() {
        return zwierzeRepo.findAll();
    }

    public Zwierze findById(UUID id) {
        var zw = zwierzeRepo.findById(id);
        if (zw.isEmpty()) {
            return null;
        }
        return zw.get();
    }

    public void delete(Zwierze zwierze) {
        zwierzeRepo.delete(zwierze);
    }

    public List<Zwierze> findByOwnerUuid(UUID wlascicielId) {
        return zwierzeRepo.findByWlascicielId(wlascicielId);
    }
}
