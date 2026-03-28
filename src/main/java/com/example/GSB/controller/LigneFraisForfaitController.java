package com.example.GSB.controller;

import com.example.GSB.model.LigneFraisForfait;
import com.example.GSB.service.LigneFraisForfaitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class LigneFraisForfaitController {

    @Autowired
    private LigneFraisForfaitService ligneForfaitService;

    @GetMapping("/lignes-forfait")
    public ResponseEntity<List<LigneFraisForfait>> getAllLignes() {
        return ResponseEntity.ok(ligneForfaitService.getAllLignes());
    }
    @GetMapping("/lignes-forfait/fiche/{ficheId}")
public ResponseEntity<List<LigneFraisForfait>> getByFiche(@PathVariable Long ficheId) {
    return ResponseEntity.ok(ligneForfaitService.getByFicheId(ficheId));
}

    @PutMapping("/lignes-forfait/{id}")
    public ResponseEntity<LigneFraisForfait> update(@PathVariable Long id, @RequestBody LigneFraisForfait ligne) {
        ligne.setId(id);
        return ResponseEntity.ok(ligneForfaitService.update(ligne));
    }
}