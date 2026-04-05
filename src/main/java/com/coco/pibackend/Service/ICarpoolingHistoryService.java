package com.coco.pibackend.Service;

import com.coco.pibackend.Entity.CarpoolingHistory;
import com.coco.pibackend.Entity.User;

import java.util.List;

public interface ICarpoolingHistoryService {
    List<CarpoolingHistory> getAllCarpoolingHistoryForUser(User user);


    public double TotalGain();
    public double GainsForWeek() ;
    public double GainsForMonth();
    public List<Double> findGainsAnneeUniversitaire() ;
    public double calculateGainsForUniversityYear();

}
