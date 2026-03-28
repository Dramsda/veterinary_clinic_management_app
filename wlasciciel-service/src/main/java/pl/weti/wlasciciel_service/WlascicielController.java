package pl.weti.wlasciciel_service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost")
@RequestMapping("/api/wlasciciel")
public class WlascicielController {

    private final RestTemplate rest;
    private final WlascicielService wlascicielService;

    public WlascicielController(RestTemplate rest, WlascicielService wlascicielService) {
        this.rest = rest;
        this.wlascicielService = wlascicielService;
    }

    // translacja encji Wlasciciea na  DTO pl.weti.wlasciciel_service.WlascicielReadDto
    private static WlascicielReadDto getWlascicielReadDto(Wlasciciel wlasciciel){
        var wlascicielReadDto = new WlascicielReadDto();
        wlascicielReadDto.setImie(wlasciciel.getImie());
        wlascicielReadDto.setNazwisko(wlasciciel.getNazwisko());

        return wlascicielReadDto;
    }

    private static WlascicielListDto getWlascicielListDto(Wlasciciel w) {
        var wlascicielListDto = new WlascicielListDto();
        wlascicielListDto.setUuid(w.getUuid());
        wlascicielListDto.setImieNazwisko( w.getImie() + " " + w.getNazwisko());
        return wlascicielListDto;
    }

    //listuj wszystkich wlascicieli
    @GetMapping("")
    public ResponseEntity<List<WlascicielListDto>> getWlasciciele() {

        var retVal = new ArrayList<WlascicielListDto>();
        var wlasciciele = wlascicielService.findAll();
        for(var wl : wlasciciele) {
            retVal.add(getWlascicielListDto(wl));
        }
        return ResponseEntity.ok(retVal);
    }

    //wyswietl jednego wlasciciela o podanym id
    @GetMapping("/{id}")
    public ResponseEntity<WlascicielReadDto> getWlasciciel(@PathVariable UUID id) {
        var wlasciciel = wlascicielService.findById(id);
        if (wlasciciel == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(getWlascicielReadDto(wlasciciel));
    }
    //usun jednego wlasciciela o podanym id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWlasciciel(@PathVariable UUID id) {
        var wlasciciel = wlascicielService.findById(id);
        if (wlasciciel == null) {
            return ResponseEntity.notFound().build();
        }
        wlascicielService.deleteById(id);
        rest.delete("http://zwierze-service:8080/api/wlasciciel/" + wlasciciel.getUuid());
        return ResponseEntity.noContent().build();
    }
    //update jednego wlasciciela o podanym id
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateWlasciciel(@PathVariable UUID id,@RequestBody WlascicielCreateUpdateDto dto) {
        var wlasciciel = wlascicielService.findById(id);
        if (wlasciciel == null) {
            return ResponseEntity.notFound().build();
        }

        wlascicielService.updateById(id,dto);
        return ResponseEntity.noContent().build();
    }

    //utowrzenie nowego wlasciciela
    @PostMapping
    public ResponseEntity<Void> createWlasciciel(@RequestBody WlascicielCreateUpdateDto dto,
                                                 UriComponentsBuilder uriBuilder) {
        var uuid = UUID.randomUUID();
        var wl = Wlasciciel.builder()
                .uuid(uuid)
                .imie(dto.getImie())
                .nazwisko(dto.getNazwisko())
                .build();

        wlascicielService.save(wl);

        rest.postForLocation("http://zwierze-service:8080/api/wlasciciel", wl.getUuid());

        URI uri = uriBuilder.path("/api/wlasciciel/{id}").buildAndExpand(uuid).toUri();
        return ResponseEntity.created(uri).build();
    }
}
