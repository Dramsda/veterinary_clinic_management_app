package pl.weti.wlasciciel_service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class WlascicielService {

    private final WlascicielRepo wlascicielRepo;

    public WlascicielService(WlascicielRepo wlascicielRepo) {
        this.wlascicielRepo = wlascicielRepo;
    }

    public Wlasciciel save(Wlasciciel wlasciciel) {
        return wlascicielRepo.save(wlasciciel);
    }

    public List<Wlasciciel> findAll() {
        return wlascicielRepo.findAll();
    }

    public Wlasciciel findById(UUID id) {
        return wlascicielRepo.findById(id).orElse(null);
    }

    public void deleteById(UUID id) {
        wlascicielRepo.deleteById(id);
    }

    public void updateById(UUID id, WlascicielCreateUpdateDto dto) {
        var wl = wlascicielRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        wl.setImie(dto.getImie());
        wl.setNazwisko(dto.getNazwisko());
        wlascicielRepo.save(wl);
    }

}
