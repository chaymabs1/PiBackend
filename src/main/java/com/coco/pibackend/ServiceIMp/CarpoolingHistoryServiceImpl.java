package com.coco.pibackend.ServiceIMp;

import com.coco.pibackend.Entity.CarpoolingHistory;
import com.coco.pibackend.Entity.User;
import com.coco.pibackend.Repo.CarpoolingHistoryRepository;
import com.coco.pibackend.Service.ICarpoolingHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class CarpoolingHistoryServiceImpl implements ICarpoolingHistoryService {
    private final CarpoolingHistoryRepository carpoolingHistoryRepository;
    @Override
    public List<CarpoolingHistory> getAllCarpoolingHistoryForUser(User user) {
        return carpoolingHistoryRepository.findByUserH(user);
    }



    @Override
    public double TotalGain() {
        return carpoolingHistoryRepository.sumGainsForUser();

    }

    @Override
    public double GainsForWeek() {
        LocalDate debutSemaine = LocalDate.now().with(DayOfWeek.MONDAY);

        // Obtenir la date de fin de la semaine (dimanche)
        LocalDate finSemaine = debutSemaine.plusDays(6); // 6 jours plus tard (dimanche)

        // Convertir LocalDate en Timestamp
        Timestamp debutSemaineTimestamp = Timestamp.valueOf(debutSemaine.atStartOfDay());
        Timestamp finSemaineTimestamp = Timestamp.valueOf(finSemaine.atStartOfDay());

        // Calculer la somme des gains des covoiturages pour cette semaine
        return carpoolingHistoryRepository.sumGainsForWeek(debutSemaineTimestamp, finSemaineTimestamp);
    }

    @Override
    public double GainsForMonth() {
            LocalDate debutMois = YearMonth.now().atDay(1);
            LocalDate finMois = YearMonth.now().atEndOfMonth();

            // Convertir LocalDate en Timestamp
            Timestamp debutMoisTimestamp = Timestamp.valueOf(debutMois.atStartOfDay());
            Timestamp finMoisTimestamp = Timestamp.valueOf(finMois.atStartOfDay());
            return carpoolingHistoryRepository.sumGainsForMonth(debutMoisTimestamp, finMoisTimestamp);
    }

    @Override
    public List<Double> findGainsAnneeUniversitaire() {
        int anneeActuelle = Year.now().getValue();
        int anneeDebut = LocalDate.now().getMonthValue() >= 9 ? anneeActuelle : anneeActuelle - 1;
        int anneeFin = LocalDate.now().getMonthValue() >= 9 ? anneeActuelle + 1 : anneeActuelle;

        List<Double> montantsParMois = new ArrayList<>();

        // Boucle sur chaque mois de l'année universitaire
        for (int mois = 9; mois <= 12; mois++) {
            List<Object[]> resultats = carpoolingHistoryRepository.findGainsAnneeUniversitaire(anneeDebut, anneeFin);
            double montantTotal = 0;
            for (Object[] resultat : resultats) {
                int moisResultat = (int) resultat[0];
                if (moisResultat == mois) {
                    montantTotal = (Double) resultat[1];
                    break;
                }
            }
            montantsParMois.add(montantTotal);
        }
        for (int mois = 1; mois <= 6; mois++) {
            List<Object[]> resultats = carpoolingHistoryRepository.findGainsAnneeUniversitaire(anneeDebut, anneeFin);
            double montantTotal = 0;
            for (Object[] resultat : resultats) {
                int moisResultat = (int) resultat[0];
                if (moisResultat == mois) {
                    montantTotal = (Double) resultat[1];
                    break;
                }
            }
            montantsParMois.add(montantTotal);
        }

        return montantsParMois;

    }
    public double calculateGainsForUniversityYear() {
        int currentYear = Year.now().getValue();
        int startYear = (LocalDate.now().getMonthValue() >= 9) ? currentYear : currentYear - 1;
        int endYear = (LocalDate.now().getMonthValue() >= 9) ? currentYear + 1 : currentYear;

        return carpoolingHistoryRepository.sumGainsForUniversityYear(startYear, endYear);
    }


}
