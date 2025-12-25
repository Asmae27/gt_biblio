package ma.xproce.gt_biblio.web;

import lombok.AllArgsConstructor;
import ma.xproce.gt_biblio.service.IEmpruntService;
import org.springframework.ui.Model;
import ma.xproce.gt_biblio.dao.entities.Emprunt;
import ma.xproce.gt_biblio.dao.repositories.UtilisateurRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;


@Controller
@RequestMapping("/Emprunts")
@AllArgsConstructor
public class EmruntController {

    private final IEmpruntService empruntService;
    private final UtilisateurRepository utilisateurRepository;


    @GetMapping("/add")
    public String addEmprunt(Model model) {
        model.addAttribute("emprunt", new Emprunt());
        model.addAttribute("utilisateurs", utilisateurRepository.findAll());
        return "addEmprunt";
    }

    @PostMapping("/save")
    public String saveEmprunt(@ModelAttribute Emprunt emprunt) {
        emprunt.setUtilisateur(
                utilisateurRepository.findById(emprunt.getUtilisateur().getId()).orElse(null)
        );

        
        empruntService.addEmprunt(emprunt);
        return "redirect:/Emprunts/list?utilisateurId=" + emprunt.getUtilisateur().getId();
    }


    @GetMapping("/list")
    public String listEmpruntsByUtilisateur(Long utilisateurId, Model model) {
        List<Emprunt> emprunts = empruntService.getEmpruntsByUtilisateur(utilisateurId);
        model.addAttribute("emprunts", emprunts);
        model.addAttribute("utilisateurId", utilisateurId);
        return "listEmprunts";
    }
}


