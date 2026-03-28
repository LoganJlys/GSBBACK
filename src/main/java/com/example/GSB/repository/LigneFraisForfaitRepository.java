package com.example.GSB.repository;

import com.example.GSB.model.LigneFraisForfait;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LigneFraisForfaitRepository extends JpaRepository<LigneFraisForfait, Long> {

    List<LigneFraisForfait> findByFraisForfaitFicheFraisId(Long ficheId);
}