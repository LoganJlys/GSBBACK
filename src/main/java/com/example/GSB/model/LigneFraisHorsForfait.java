package com.example.GSB.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "ligne_frais_hors_forfait")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneFraisHorsForfait {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String libelle;

    private float montant;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "fiche_frais_id")
    private FicheFrais ficheFrais;  }