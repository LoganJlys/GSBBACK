package com.example.GSB.service;

import com.example.GSB.model.LigneFraisForfait;
import com.example.GSB.repository.LigneFraisForfaitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LigneFraisForfaitService {

    @Autowired
    private LigneFraisForfaitRepository ligneForfaitRepository;

    public List<LigneFraisForfait> getAllLignes() {
        return ligneForfaitRepository.findAll();
    }

    public LigneFraisForfait update(LigneFraisForfait ligne) {
        return ligneForfaitRepository.save(ligne);
    }

    public List<LigneFraisForfait> getByFicheId(Long ficheId) {
        return ligneForfaitRepository.findByFraisForfaitFicheFraisId(ficheId);
    }
}