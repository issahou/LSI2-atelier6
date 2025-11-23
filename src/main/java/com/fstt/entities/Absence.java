package com.fstt.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "absence")
public class Absence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(length = 255)
    private String motif;

    @Column(nullable = false)
    private boolean justifie = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    // Constructeurs
    public Absence() {}

    public Absence(LocalDate date, String motif, boolean justifie, Etudiant etudiant) {
        this.date = date;
        this.motif = motif;
        this.justifie = justifie;
        this.etudiant = etudiant;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public boolean isJustifie() { return justifie; }
    public void setJustifie(boolean justifie) { this.justifie = justifie; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    @Override
    public String toString() {
        return "Absence du " + date + " - " + etudiant.getNomComplet();
    }
}