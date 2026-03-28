package com.example.GSB.service;

import com.example.GSB.model.LigneFraisHorsForfait;
import com.example.GSB.repository.LigneFraisHorsForfaitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LigneFraisHorsForfaitService {

    @Autowired
    private LigneFraisHorsForfaitRepository ligneHorsRepository;

    public List<LigneFraisHorsForfait> getAllLignesHors() {
        return ligneHorsRepository.findAll();
    }

    public List<LigneFraisHorsForfait> getByFicheId(Long ficheId) {
        return ligneHorsRepository.findByFicheFraisId(ficheId);
    }

    public LigneFraisHorsForfait create(LigneFraisHorsForfait ligne) {
        return ligneHorsRepository.save(ligne);
    }

    public LigneFraisHorsForfait update(LigneFraisHorsForfait ligne) {
        return ligneHorsRepository.save(ligne);
    }

    public void delete(Long id) {
        ligneHorsRepository.deleteById(id);
    }
}