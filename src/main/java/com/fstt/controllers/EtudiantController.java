package com.fstt.controllers;

import com.fstt.entities.Etudiant;
import com.fstt.entities.Classe;
import com.fstt.services.EtudiantService;
import com.fstt.services.ClasseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public String listEtudiants(Model model) {
        List<Etudiant> etudiants = etudiantService.getAllEtudiants();
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("title", "Liste des Étudiants");
        return "etudiants/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        Etudiant etudiant = new Etudiant();
        List<Classe> classes = classeService.getAllClasses();
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("classes", classes);
        model.addAttribute("title", "Nouvel Étudiant");
        return "etudiants/create";
    }

    @PostMapping("/create")
    public String createEtudiant(@ModelAttribute Etudiant etudiant) {
        etudiantService.saveEtudiant(etudiant);
        return "redirect:/etudiants";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantService.getEtudiantById(id);
        List<Classe> classes = classeService.getAllClasses();
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("classes", classes);
        model.addAttribute("title", "Modifier l'Étudiant");
        return "etudiants/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateEtudiant(@PathVariable Long id, @ModelAttribute Etudiant etudiant) {
        etudiant.setId(id);
        etudiantService.saveEtudiant(etudiant);
        return "redirect:/etudiants";
    }

    @GetMapping("/delete/{id}")
    public String deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return "redirect:/etudiants";
    }

    @GetMapping("/search")
    public String searchEtudiants(@RequestParam String keyword, Model model) {
        List<Etudiant> etudiants = etudiantService.searchEtudiants(keyword);
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("keyword", keyword);
        model.addAttribute("title", "Résultats de recherche");
        return "etudiants/list";
    }
}