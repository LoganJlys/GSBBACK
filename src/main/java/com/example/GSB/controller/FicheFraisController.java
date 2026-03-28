package com.example.GSB.controller;

import com.example.GSB.model.FicheFrais;
import com.example.GSB.service.FicheFraisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class FicheFraisController {

    @Autowired
    private FicheFraisService ficheFraisService;

    @GetMapping("/fiches")
    public ResponseEntity<List<FicheFrais>> getAllFiches() {
        return ResponseEntity.ok(ficheFraisService.getAllFiches());
    }

    @GetMapping("/fiches/{id}")
    public ResponseEntity<FicheFrais> getFicheById(@PathVariable Long id) {
        return ficheFraisService.getFicheById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/fiches/visiteur/{userId}")
    public ResponseEntity<List<FicheFrais>> getFichesByVisiteur(@PathVariable Long userId) {
        return ResponseEntity.ok(ficheFraisService.getFichesByUserId(userId));
    }

    @GetMapping("/fiches/visiteur/{userId}/mois/{mois}")
    public ResponseEntity<?> getFicheByMois(@PathVariable Long userId, @PathVariable int mois) {
        return ficheFraisService.getFicheByUserIdAndMois(userId, mois)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/fiches")
    public ResponseEntity<FicheFrais> createFiche(@RequestBody FicheFrais fiche) {
        return ResponseEntity.ok(ficheFraisService.createFiche(fiche));
    }

    @PutMapping("/fiches/{id}")
    public ResponseEntity<FicheFrais> updateFiche(@PathVariable Long id, @RequestBody FicheFrais fiche) {
        fiche.setId(id);
        return ResponseEntity.ok(ficheFraisService.updateFiche(fiche));
    }
}