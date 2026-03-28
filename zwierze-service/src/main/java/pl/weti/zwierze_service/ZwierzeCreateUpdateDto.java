package pl.weti.zwierze_service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZwierzeCreateUpdateDto {
    private String imie;
    private LocalDate dataUrodzenia;
}
