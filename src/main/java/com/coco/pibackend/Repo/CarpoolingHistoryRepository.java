package com.coco.pibackend.Repo;

import com.coco.pibackend.Entity.CarpoolingHistory;
import com.coco.pibackend.Entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.List;

public interface CarpoolingHistoryRepository extends JpaRepository<CarpoolingHistory, Integer> {

    List<CarpoolingHistory> findByUserH(User user);
    @Query("SELECT SUM((c.montantContribution * (4 - c.nbrPlaceDisponibles))) FROM CarpoolingHistory c ")
    double sumGainsForUser();

    @Query("SELECT SUM((c.montantContribution * (4 - c.nbrPlaceDisponibles))) " +
            "FROM CarpoolingHistory c " +
            "WHERE (YEAR(c.heureDepart) = :anneeDebut AND MONTH(c.heureDepart) >= 9) " +
            "OR (YEAR(c.heureDepart) = :anneeFin AND MONTH(c.heureDepart) <= 6)")
    double sumGainsForUniversityYear(@Param("anneeDebut") int anneeDebut, @Param("anneeFin") int anneeFin);


    @Query("SELECT SUM((c.montantContribution * (4 - c.nbrPlaceDisponibles))) " +
            "FROM CarpoolingHistory c " +
            "WHERE c.heureDepart >= :debutSemaine AND c.heureDepart <= :finSemaine ")
    double sumGainsForWeek(@Param("debutSemaine") Timestamp debutSemaine,
                           @Param("finSemaine") Timestamp finSemaine);

    @Query("SELECT SUM((c.montantContribution * (4 - c.nbrPlaceDisponibles))) " +
            "FROM CarpoolingHistory c " +
            "WHERE c.heureDepart >= :debutMois AND c.heureDepart <= :finMois ")
    double sumGainsForMonth(@Param("debutMois") Timestamp debutMois,
                            @Param("finMois") Timestamp finMois);

    @Query("SELECT MONTH(ch.heureDepart), COALESCE(SUM(ch.montantContribution * (4 - ch.nbrPlaceDisponibles)), 0) " +
            "FROM CarpoolingHistory ch " +
            "WHERE (YEAR(ch.heureDepart) = :anneeDebut AND MONTH(ch.heureDepart) >= 9) " +
            "OR (YEAR(ch.heureDepart) = :anneeFin AND MONTH(ch.heureDepart) <= 6) " +
            "GROUP BY MONTH(ch.heureDepart)")
    List<Object[]> findGainsAnneeUniversitaire(@Param("anneeDebut") int anneeDebut, @Param("anneeFin") int anneeFin);
}