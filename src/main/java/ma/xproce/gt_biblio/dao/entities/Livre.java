package ma.xproce.gt_biblio.dao.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.xproce.gt_biblio.dao.entities.enumeration.Status;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Livre {
    @Id @GeneratedValue
    private Long id;
    private String titre;
    private String auteur;
    private LocalDate datePublication;
    private boolean isbn;
    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    private Utilisateur user;

    @OneToMany(mappedBy = "livre")
    private List<Emprunt> emprunts;
}
