package ma.xproce.gt_biblio.dao.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Emprunt {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDate dateEmplrunt;
    private LocalDate dateRetourPrevu;

    @ManyToOne
    private Livre livre;

    @ManyToOne
    private Utilisateur utilisateur;
}
