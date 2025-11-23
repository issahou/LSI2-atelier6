package com.fstt.controllers;

import com.fstt.entities.Absence;
import com.fstt.entities.Etudiant;
import com.fstt.services.AbsenceService;
import com.fstt.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/absences")
public class AbsenceController {

    @Autowired
    private AbsenceService absenceService;

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public String listAbsences(Model model) {
        List<Absence> absences = absenceService.getAllAbsences();
        model.addAttribute("absences", absences);
        model.addAttribute("title", "Liste des Absences");
        return "absences/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        Absence absence = new Absence();
        absence.setDate(LocalDate.now());
        List<Etudiant> etudiants = etudiantService.getAllEtudiants();
        model.addAttribute("absence", absence);
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("title", "Nouvelle Absence");
        return "absences/create";
    }

    @PostMapping("/create")
    public String createAbsence(@ModelAttribute Absence absence) {
        absenceService.saveAbsence(absence);
        return "redirect:/absences";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Absence absence = absenceService.getAbsenceById(id);
        List<Etudiant> etudiants = etudiantService.getAllEtudiants();
        model.addAttribute("absence", absence);
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("title", "Modifier l'Absence");
        return "absences/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateAbsence(@PathVariable Long id, @ModelAttribute Absence absence) {
        absence.setId(id);
        absenceService.saveAbsence(absence);
        return "redirect:/absences";
    }

    @GetMapping("/delete/{id}")
    public String deleteAbsence(@PathVariable Long id) {
        absenceService.deleteAbsence(id);
        return "redirect:/absences";
    }

    @GetMapping("/by-etudiant/{etudiantId}")
    public String getAbsencesByEtudiant(@PathVariable Long etudiantId, Model model) {
        List<Absence> absences = absenceService.getAbsencesByEtudiant(etudiantId);
        Etudiant etudiant = etudiantService.getEtudiantById(etudiantId);
        model.addAttribute("absences", absences);
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("title", "Absences de " + etudiant.getNomComplet());
        return "absences/list-by-etudiant";
    }
}