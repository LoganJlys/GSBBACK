package com.example.GSB.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "frais_forfait")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraisForfait {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String libelle;

    private float montant;

    @ManyToOne
    @JoinColumn(name = "fiche_frais_id")
    private FicheFrais ficheFrais;  }