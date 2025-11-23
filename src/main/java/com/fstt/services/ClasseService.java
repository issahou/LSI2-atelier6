package com.fstt.services;

import com.fstt.entities.Classe;
import java.util.List;

public interface ClasseService {
    List<Classe> getAllClasses();
    Classe getClasseById(Long id);
    Classe saveClasse(Classe classe);
    void deleteClasse(Long id);
}