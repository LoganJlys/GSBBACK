package com.example.GSB.controller;

import com.example.GSB.model.FraisForfait;
import com.example.GSB.service.FraisForfaitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class FraisForfaitController {

    @Autowired
    private FraisForfaitService fraisForfaitService;

    @GetMapping("/frais-forfait")
    public ResponseEntity<List<FraisForfait>> getAllFraisForfait() {
        return ResponseEntity.ok(fraisForfaitService.getAllFraisForfait());
    }
}