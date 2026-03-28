package com.example.GSB.service;

import com.example.GSB.model.FicheFrais;
import com.example.GSB.model.FraisForfait;
import com.example.GSB.model.LigneFraisForfait;
import com.example.GSB.repository.FicheFraisRepository;
import com.example.GSB.repository.FraisForfaitRepository;
import com.example.GSB.repository.LigneFraisForfaitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FicheFraisService {

    @Autowired
    private FicheFraisRepository ficheFraisRepository;

    @Autowired
    private FraisForfaitRepository fraisForfaitRepository;

    @Autowired
    private LigneFraisForfaitRepository ligneForfaitRepository;

    public List<FicheFrais> getAllFiches() {
        return ficheFraisRepository.findAll();
    }

    public Optional<FicheFrais> getFicheById(Long id) {
        return ficheFraisRepository.findById(id);
    }

    public List<FicheFrais> getFichesByUserId(Long userId) {
        return ficheFraisRepository.findByUserId(userId);
    }

    public Optional<FicheFrais> getFicheByUserIdAndMois(Long userId, int mois) {
        return ficheFraisRepository.findByUserIdAndMois(userId, mois);
    }

    public FicheFrais createFiche(FicheFrais fiche) {
        // Clôture les fiches EN_COURS du même visiteur
        List<FicheFrais> fichesPrecedentes = ficheFraisRepository.findByUserId(fiche.getUser().getId());
        for (FicheFrais f : fichesPrecedentes) {
            if (f.getMois() != fiche.getMois() && "EN_COURS".equals(f.getStatut())) {
                f.setStatut("CLOTUREE");
                f.setDateModif(LocalDate.now());
                ficheFraisRepository.save(f);
            }
        }

        // Crée la nouvelle fiche
        FicheFrais savedFiche = ficheFraisRepository.save(fiche);

        String[][] types = {
            {"Restauration", "25"},
            {"Hébergement", "80"},
            {"Kilométrique", "15"}
        };

        for (String[] type : types) {
            FraisForfait ff = new FraisForfait();
            ff.setLibelle(type[0]);
            ff.setMontant(Float.parseFloat(type[1]));
            ff.setFicheFrais(savedFiche);
            FraisForfait savedFf = fraisForfaitRepository.save(ff);

            LigneFraisForfait ligne = new LigneFraisForfait();
            ligne.setQuantite(0);
            ligne.setFraisForfait(savedFf);
            ligneForfaitRepository.save(ligne);
        }

        return savedFiche;
    }

    public FicheFrais updateFiche(FicheFrais fiche) {
        return ficheFraisRepository.save(fiche);
    }
}