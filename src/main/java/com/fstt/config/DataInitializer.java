package com.fstt.config;

import com.fstt.entities.Classe;
import com.fstt.entities.Etudiant;
import com.fstt.services.ClasseService;
import com.fstt.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ClasseService classeService;

    @Autowired
    private EtudiantService etudiantService;

    @Override
    public void run(String... args) throws Exception {
        // Création de classes de test
        Classe petiteSection = new Classe("Petite Section");
        Classe moyenneSection = new Classe("Moyenne Section");
        Classe grandeSection = new Classe("Grande Section");

        classeService.saveClasse(petiteSection);
        classeService.saveClasse(moyenneSection);
        classeService.saveClasse(grandeSection);

        // Création d'étudiants de test
        Etudiant etudiant1 = new Etudiant("Dupont", "Jean",
                LocalDate.of(2020, 5, 15), petiteSection);
        Etudiant etudiant2 = new Etudiant("Martin", "Marie",
                LocalDate.of(2019, 8, 22), moyenneSection);
        Etudiant etudiant3 = new Etudiant("Bernard", "Pierre",
                LocalDate.of(2018, 3, 10), grandeSection);

        etudiantService.saveEtudiant(etudiant1);
        etudiantService.saveEtudiant(etudiant2);
        etudiantService.saveEtudiant(etudiant3);
    }
}