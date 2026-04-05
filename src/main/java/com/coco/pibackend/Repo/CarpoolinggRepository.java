package com.coco.pibackend.Repo;

import com.coco.pibackend.Entity.Carpoolingg;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface CarpoolinggRepository extends JpaRepository<Carpoolingg, Integer> {
  /*  @Query("SELECT c.user.username FROM Carpoolingg WHERE c.id_anno_cov = :idC")
    String findUsernameByCarpoolingId(@Param("idC") int idC);*/

    List<Carpoolingg> findByDestinationAndLieuDepartAndHeureDepartBetween(String destination, String lieuDepart, Date heureDepartMin, Date heureDepartMax);

    @Query("SELECT c FROM Carpoolingg c JOIN FETCH c.chercheurs")
    List<Carpoolingg> findAllWithChercheurs();

    @Query("SELECT COUNT(u) FROM Carpoolingg c JOIN c.chercheurs u WHERE c.id_anno_cov = :carpoolingId")
    int countChercheursForCarpooling(int carpoolingId);

    @Query("SELECT COUNT(u) FROM Carpoolingg c JOIN c.utilisateursConfirmes u WHERE c.id_anno_cov = :carpoolingId")
    int countAcceptedForCarpooling(int carpoolingId);

    @Query("SELECT c FROM Carpoolingg c WHERE  c.heureDepart < :currentDate")
    List<Carpoolingg> findExpiredOrFullCarpoolings(@Param("currentDate") Date currentDate);

}