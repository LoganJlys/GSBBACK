package com.example.GSB.controller;

import com.example.GSB.model.LigneFraisHorsForfait;
import com.example.GSB.service.LigneFraisHorsForfaitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class LigneFraisHorsForfaitController {

    @Autowired
    private LigneFraisHorsForfaitService ligneHorsService;

    @GetMapping("/lignes-hors-forfait")
    public ResponseEntity<List<LigneFraisHorsForfait>> getAllLignesHors() {
        return ResponseEntity.ok(ligneHorsService.getAllLignesHors());
    }

    @GetMapping("/lignes-hors-forfait/fiche/{ficheId}")
    public ResponseEntity<List<LigneFraisHorsForfait>> getByFiche(@PathVariable Long ficheId) {
        return ResponseEntity.ok(ligneHorsService.getByFicheId(ficheId));
    }

    @PostMapping("/lignes-hors-forfait")
    public ResponseEntity<LigneFraisHorsForfait> create(@RequestBody LigneFraisHorsForfait ligne) {
        return ResponseEntity.ok(ligneHorsService.create(ligne));
    }

    @PutMapping("/lignes-hors-forfait/{id}")
    public ResponseEntity<LigneFraisHorsForfait> update(@PathVariable Long id, @RequestBody LigneFraisHorsForfait ligne) {
        ligne.setId(id);
        return ResponseEntity.ok(ligneHorsService.update(ligne));
    }

    @DeleteMapping("/lignes-hors-forfait/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        ligneHorsService.delete(id);
        return ResponseEntity.ok().build();
    }
}