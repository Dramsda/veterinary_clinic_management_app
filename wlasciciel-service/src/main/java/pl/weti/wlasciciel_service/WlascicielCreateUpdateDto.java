package pl.weti.wlasciciel_service;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WlascicielCreateUpdateDto {
    private String imie;
    private String nazwisko;
}
