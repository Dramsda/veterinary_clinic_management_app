package pl.weti.zwierze_service;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "zwierzeta")
@Data
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Zwierze implements Comparable<Zwierze>, Serializable {
    @Id
    private UUID uuid;
    private String imie;
    private LocalDate dataUrodzenia;
    private UUID wlascicielId;

    @Override
    public int compareTo(Zwierze inneZwierze) {
        return this.dataUrodzenia.compareTo(inneZwierze.dataUrodzenia);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zwierze zwierze = (Zwierze) o;
        return Objects.equals(uuid, zwierze.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}


