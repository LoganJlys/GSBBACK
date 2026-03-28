package com.example.GSB.repository;

import com.example.GSB.model.FraisForfait;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FraisForfaitRepository extends JpaRepository<FraisForfait, Long> {}
    
