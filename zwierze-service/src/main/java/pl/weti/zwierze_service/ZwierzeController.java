package pl.weti.zwierze_service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost")
public class ZwierzeController {

    private final ZwierzeService zwierzeService;
    private final WlascicielSimplifiedService wlascicielSimplifiedService;

    public ZwierzeController(ZwierzeService zwierzeService,
                             WlascicielSimplifiedService wlascicielSimplifiedService) {
        this.zwierzeService = zwierzeService;
        this.wlascicielSimplifiedService = wlascicielSimplifiedService;
    }

    // funkcja do zamiany Zwierze na ZwierzeReadDto
    public static ZwierzeReadDto getZwierzeReadDto(Zwierze zwierze){
        var zwierzeReadDto = new ZwierzeReadDto();
        zwierzeReadDto.setId(zwierze.getUuid());
        zwierzeReadDto.setImie(zwierze.getImie());
        zwierzeReadDto.setDataUrodzenia(zwierze.getDataUrodzenia());
        zwierzeReadDto.setWlascicielId(zwierze.getWlascicielId());

        return zwierzeReadDto;
    }

    //wyswietlenie listy zwierzat
    @GetMapping("/api/zwierze")
    public ResponseEntity<List<ZwierzeReadDto>> getZwierze() {

        var retVal = new ArrayList<ZwierzeReadDto>();
        var zwierzeta = zwierzeService.findAll();
        for(var zw : zwierzeta) {
            retVal.add(getZwierzeReadDto(zw));
        }
        return ResponseEntity.ok(retVal);
    }

    //wyswietlenie listy zwierzat dla wlasciciela
    @GetMapping("/api/wlasciciel/{wlascicielId}/zwierzeta")
    public ResponseEntity<List<ZwierzeReadDto>> getZwierzakiWlasciciela(@PathVariable UUID wlascicielId) {
        List<Zwierze> zwierzeta = zwierzeService.findByOwnerUuid(wlascicielId);
        var retVal = new ArrayList<ZwierzeReadDto>();
        for(var zw : zwierzeta) {
            retVal.add(getZwierzeReadDto(zw));
        }

        return ResponseEntity.ok(retVal);
    }

    //wysiwetlenie zwierzecia
    @GetMapping("/api/zwierze/{idZw}")
    public ResponseEntity<ZwierzeReadDto> getZwierze(@PathVariable UUID idZw) {
        var zwierze = zwierzeService.findById(idZw);
        if (zwierze == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(getZwierzeReadDto(zwierze));
    }

    //usuniecie zwierzecia
    @DeleteMapping("/api/zwierze/{idZw}")
    public ResponseEntity<Void> deleteZwierze(@PathVariable UUID idZw) {
        var zwierze = zwierzeService.findById(idZw);
        if (zwierze == null) {
            return ResponseEntity.notFound().build();
        }
        zwierzeService.delete(zwierze);

        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/api/wlasciciel/{wlascicielId}/zwierzeta/{zwierzeId}")
    public ResponseEntity<Void> deleteZwierzeWlasciciela(@PathVariable UUID wlascicielId,
                                                         @PathVariable UUID zwierzeId) {
        var zwierze = zwierzeService.findById(zwierzeId);

        if (zwierze == null || !zwierze.getWlascicielId().equals(wlascicielId)) {
            return ResponseEntity.notFound().build();
        }

        zwierzeService.delete(zwierze);

        return ResponseEntity.noContent().build();
    }

    //stworzenie zwierzecia dla danego wlasciciela
    @PostMapping("/api/wlasciciel/{wlascicielId}/zwierzeta")
    public ResponseEntity<Void> createZwierze(@PathVariable UUID wlascicielId,
                                                 @RequestBody ZwierzeCreateUpdateDto dto,
                                                 UriComponentsBuilder uriBuilder) {
        if (wlascicielSimplifiedService.findById(wlascicielId) == null) {
            return ResponseEntity.notFound().build();
        }

        var uuid = UUID.randomUUID();
        var zw = Zwierze.builder()
                .uuid(uuid)
                .wlascicielId(wlascicielId)
                .imie(dto.getImie())
                .dataUrodzenia(dto.getDataUrodzenia())
                .build();

        zwierzeService.save(zw);

        URI uri = uriBuilder.path("/api/zwierze/{uuid}").buildAndExpand(uuid).toUri();
        return ResponseEntity.created(uri).build();
    }
    @PutMapping("/api/zwierze/{id}")
    public ResponseEntity<Void> updateZwierze(@PathVariable UUID id,
                                              @RequestBody ZwierzeCreateUpdateDto dto) {
        var zwierze = zwierzeService.findById(id);
        if (zwierze == null) {
            return ResponseEntity.notFound().build();
        }
        zwierze.setImie(dto.getImie());
        zwierze.setDataUrodzenia(dto.getDataUrodzenia());

        zwierzeService.save(zwierze);

        return ResponseEntity.noContent().build();
    }

}
