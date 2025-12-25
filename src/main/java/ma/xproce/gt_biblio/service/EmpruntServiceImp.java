package ma.xproce.gt_biblio.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import ma.xproce.gt_biblio.dao.entities.Emprunt;
import ma.xproce.gt_biblio.dao.entities.Utilisateur;
import ma.xproce.gt_biblio.dao.repositories.EmpruntRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class EmpruntServiceImp implements IEmpruntService {
    private final EmpruntRepository empruntRepository;

    public Emprunt addEmprunt(Emprunt emprunt) {
        return empruntRepository.save(emprunt);
    }

    @Override
    public List<Emprunt> getEmpruntsByUtilisateur(Long utilisateurId) {
        return empruntRepository.findByUtilisateurId(utilisateurId);
    }
}

