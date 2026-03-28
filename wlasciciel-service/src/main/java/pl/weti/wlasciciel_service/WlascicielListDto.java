package pl.weti.wlasciciel_service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WlascicielListDto {
    private UUID uuid;
    private String imieNazwisko;
}

