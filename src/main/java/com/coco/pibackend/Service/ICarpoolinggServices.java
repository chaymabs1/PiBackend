package com.coco.pibackend.Service;


import com.coco.pibackend.Entity.CarpoolingHistory;
import com.coco.pibackend.Entity.Carpoolingg;
import com.coco.pibackend.Entity.SearchRequest;


import java.util.Date;
import java.util.List;

public interface ICarpoolinggServices {
    Carpoolingg addCarpooling(Carpoolingg carpooling);
    Carpoolingg saveCarpooling(Carpoolingg carpooling);
    Carpoolingg updateCarpooling(Carpoolingg carpooling);
    List<Carpoolingg> retrieveAllCarpooling();
    Carpoolingg retrieveCarpooling(int id_anno_cov);
    void remooveCarpooling(int id_anno_cov);

    public List<Carpoolingg> searchCarpoolingsByDestinationAndLieuDepartAndHeureDepart(String destination, String lieuDepart, Date heureDepart);
    public Carpoolingg getCarpoolingDetails(int carpoolingId);
    public void bookCarpooling(int id_anno_cov);

    public void acceptUserForCarpooling(int carpoolingId, Long userId);

    public void refuseUserForCarpooling(int carpoolingId, Long userId);

    public int countChercheursForCarpooling(int carpoolingId) ;

    public int countAcceptedForCarpooling(int carpoolingId) ;

   // public void moveCarpoolingsToHistory() ;
    List<CarpoolingHistory> retrieveAllHistory();

    public String sendSMS(int id_user);


    public boolean updateRating(int carpoolingId, int rating);
    public float calculateAverageRatingForCarpooling(Carpoolingg carpooling) ;

    public void addSearchRequest(SearchRequest request);


}
