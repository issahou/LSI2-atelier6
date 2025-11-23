package com.fstt.services;

import com.fstt.entities.Absence;
import java.time.LocalDate;
import java.util.List;

public interface AbsenceService {
    List<Absence> getAllAbsences();
    Absence getAbsenceById(Long id);
    Absence saveAbsence(Absence absence);
    void deleteAbsence(Long id);
    List<Absence> getAbsencesByEtudiant(Long etudiantId);
    List<Absence> getAbsencesByClasse(Long classeId);
    List<Absence> getAbsencesByDateRange(LocalDate startDate, LocalDate endDate);
}