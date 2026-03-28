package com.example.GSB.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ligne_frais_forfait")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneFraisForfait {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantite;

    @ManyToOne
    @JoinColumn(name = "frais_forfait_id")
    private FraisForfait fraisForfait;
}