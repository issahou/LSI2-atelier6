package com.fstt.services;

import com.fstt.entities.Etudiant;
import java.util.List;

public interface EtudiantService {
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantById(Long id);
    Etudiant saveEtudiant(Etudiant etudiant);
    void deleteEtudiant(Long id);
    List<Etudiant> getEtudiantsByClasse(Long classeId);
    List<Etudiant> searchEtudiants(String keyword);
}