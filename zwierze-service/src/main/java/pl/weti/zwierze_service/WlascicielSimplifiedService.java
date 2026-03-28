package pl.weti.zwierze_service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class WlascicielSimplifiedService {

    private final WlascicielSimplifiedRepo wlascicielSimplifiedRepo;

    public WlascicielSimplifiedService(WlascicielSimplifiedRepo wlascicielSimplifiedRepo) {
        this.wlascicielSimplifiedRepo = wlascicielSimplifiedRepo;
    }

    public WlascicielSimplified save(WlascicielSimplified wlasciciel) {
        return wlascicielSimplifiedRepo.save(wlasciciel);
    }

    public List<WlascicielSimplified> findAll() {
        return wlascicielSimplifiedRepo.findAll();
    }

    public WlascicielSimplified findById(UUID id) {
        return wlascicielSimplifiedRepo.findById(id).orElse(null);
    }

    public void deleteById(UUID id) {
        wlascicielSimplifiedRepo.deleteById(id);
    }

    public void create(UUID id) {
        var w = wlascicielSimplifiedRepo.findById(id);

        if (!w.isEmpty()) {
            throw new RuntimeException("Already exists");
        }
        var wl = WlascicielSimplified.builder().uuid(id).build();
        wlascicielSimplifiedRepo.save(wl);
    }

}
