package com.example.GSB.service;

import com.example.GSB.model.FraisForfait;
import com.example.GSB.repository.FraisForfaitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class FraisForfaitService {
    @Autowired
    private FraisForfaitRepository fraisForfaitRepository;

    public List<FraisForfait> getAllFraisForfait() {
        return fraisForfaitRepository.findAll();
    }
}