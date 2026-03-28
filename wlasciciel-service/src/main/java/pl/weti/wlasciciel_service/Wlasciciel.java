package pl.weti.wlasciciel_service;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "wlasciciele")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Wlasciciel implements Comparable<Wlasciciel>, Serializable {
    @Id
    private UUID uuid;
    private String imie;
    private String nazwisko;

    @Override
    public String toString() {
        return "pl.weti.wlasciciel_service.Wlasciciel(" +
                "uuid=" + uuid +
                ", imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ')';
    }

    @Override
    public int compareTo(Wlasciciel innyWlasciel) {
        var zwroc = this.nazwisko.compareTo(innyWlasciel.nazwisko);
        if(zwroc == 0)
        {
            zwroc = this.imie.compareTo(innyWlasciel.imie);
        }
        return zwroc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Wlasciciel that = (Wlasciciel) o;
        return Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }

}
