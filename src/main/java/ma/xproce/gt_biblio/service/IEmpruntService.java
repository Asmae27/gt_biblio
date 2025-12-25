package ma.xproce.gt_biblio.service;

import ma.xproce.gt_biblio.dao.entities.Emprunt;
import ma.xproce.gt_biblio.dao.entities.Utilisateur;

import java.util.List;

public interface IEmpruntService {
    Emprunt addEmprunt(Emprunt emprunt);
    List<Emprunt> getEmpruntsByUtilisateur(Long utilisateurId);

}
