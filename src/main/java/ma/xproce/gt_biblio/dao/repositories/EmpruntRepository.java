package ma.xproce.gt_biblio.dao.repositories;

import ma.xproce.gt_biblio.dao.entities.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EmpruntRepository extends JpaRepository<Emprunt,Long> {
    List<Emprunt> findByUtilisateurId(Long utilisateurId);
}

