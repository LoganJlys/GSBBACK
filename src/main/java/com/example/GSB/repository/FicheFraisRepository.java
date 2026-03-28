package com.example.GSB.repository;

import com.example.GSB.model.FicheFrais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FicheFraisRepository extends JpaRepository<FicheFrais, Long> {
    List<FicheFrais> findByUserId(Long userId);
    Optional<FicheFrais> findByUserIdAndMois(Long userId, int mois);
}