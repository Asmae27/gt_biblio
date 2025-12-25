package ma.xproce.gt_biblio.dao.repositories;

import ma.xproce.gt_biblio.dao.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {
}
