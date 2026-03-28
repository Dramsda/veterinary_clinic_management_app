package pl.weti.zwierze_service;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "wlasciciele")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WlascicielSimplified {
    @Id
    private UUID uuid;
}
