package com.example.GSB.repository;

import com.example.GSB.model.LigneFraisHorsForfait;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LigneFraisHorsForfaitRepository extends JpaRepository<LigneFraisHorsForfait, Long> {

    List<LigneFraisHorsForfait> findByFicheFraisId(Long ficheId);
}