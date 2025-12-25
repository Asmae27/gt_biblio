package ma.xproce.gt_biblio.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {
    @Id
    @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;
    private String email;

    @OneToMany(mappedBy = "user")
    private List<Livre> livree;

    @OneToMany(mappedBy = "utilisateur")
    private List<Emprunt> emprunts;
}
