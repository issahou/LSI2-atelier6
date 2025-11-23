package com.fstt.repositories;

import com.fstt.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByClasseId(Long classeId);

    @Query("SELECT e FROM Etudiant e WHERE e.nom LIKE %:keyword% OR e.prenom LIKE %:keyword%")
    List<Etudiant> searchByKeyword(@Param("keyword") String keyword);

    List<Etudiant> findByNomContainingOrPrenomContaining(String nom, String prenom);
}