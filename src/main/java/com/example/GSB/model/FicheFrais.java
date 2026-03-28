package com.example.GSB.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "fiche_frais")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FicheFrais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int mois;

    @Column(name = "date_modif")
    private LocalDate dateModif;

    private String statut;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}