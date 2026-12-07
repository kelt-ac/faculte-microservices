package ma.uae.faculte.etudiantservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "filieres_snapshot")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class FiliereSnapshot {
    @Id
    private Long id;
    private String code;
    private String libelle;
    private boolean active;
}
