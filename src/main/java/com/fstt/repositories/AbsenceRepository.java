package com.fstt.repositories;

import com.fstt.entities.Absence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AbsenceRepository extends JpaRepository<Absence, Long> {

    List<Absence> findByEtudiantId(Long etudiantId);

    List<Absence> findByDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("SELECT a FROM Absence a WHERE a.etudiant.classe.id = :classeId")
    List<Absence> findByClasseId(@Param("classeId") Long classeId);

    @Query("SELECT a FROM Absence a WHERE a.etudiant.id = :etudiantId AND a.date BETWEEN :startDate AND :endDate")
    List<Absence> findByEtudiantAndPeriod(@Param("etudiantId") Long etudiantId,
                                          @Param("startDate") LocalDate startDate,
                                          @Param("endDate") LocalDate endDate);
}