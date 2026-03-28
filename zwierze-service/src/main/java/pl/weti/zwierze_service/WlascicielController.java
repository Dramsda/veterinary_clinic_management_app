package pl.weti.zwierze_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost")
public class WlascicielController {

    private final WlascicielSimplifiedService wlascicielSimplifiedService;
    private final ZwierzeService zwierzeService;

    public WlascicielController(WlascicielSimplifiedService wlascicielSimplifiedService, ZwierzeService zwierzeService) {
        this.wlascicielSimplifiedService = wlascicielSimplifiedService;
        this.zwierzeService = zwierzeService;
    }

    @PostMapping("/api/wlasciciel")
    public ResponseEntity<Void> addWlasciciel(@RequestBody UUID idWl) {
        if (wlascicielSimplifiedService.findById(idWl) != null) {
            return ResponseEntity.badRequest().build();
        }
        var wl = WlascicielSimplified.builder().uuid(idWl).build();
        wlascicielSimplifiedService.save(wl);
        log.info("zwierze-service Dodawanie wlasciela {}", idWl);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/api/wlasciciel/{idWl}")
    public ResponseEntity<Void> deleteWlasciciel(@PathVariable UUID idWl) {
        if (wlascicielSimplifiedService.findById(idWl) == null) {
            return ResponseEntity.notFound().build();
        }
        wlascicielSimplifiedService.deleteById(idWl);

        zwierzeService.findByOwnerUuid(idWl).forEach(z -> {
            zwierzeService.delete(z);
            log.info("zwierze-service Kasowanie zwierzecia {} wlasciela {}", z.getUuid(), idWl);
        });
        log.info("zwierze-service Kasowanie wlasciela {}", idWl);

        return ResponseEntity.noContent().build();
    }

}
