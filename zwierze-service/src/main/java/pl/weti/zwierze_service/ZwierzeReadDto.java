package pl.weti.zwierze_service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ZwierzeReadDto {
    private UUID id;
    private String imie;
    private LocalDate dataUrodzenia;
    private UUID wlascicielId;
}
