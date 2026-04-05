package com.coco.pibackend.ServiceIMp;


import com.coco.pibackend.Entity.*;
import com.coco.pibackend.Repo.CarpoolingHistoryRepository;
import com.coco.pibackend.Repo.CarpoolinggRepository;
import com.coco.pibackend.Repo.UserRepo;
import com.coco.pibackend.Service.ICarpoolinggServices;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class CarpoolinggServicesImpl implements ICarpoolinggServices {
    private final CarpoolinggRepository carpoolingRepository;
   private final UserRepo userRepository;
    private final CarpoolingHistoryRepository carpoolingHistoryRepository;
    private final CarpoolingHistoryServiceImpl carpoolingHistoryService;
    private final EmailServiceImpl emailService;


    @Override
    public Carpoolingg addCarpooling(Carpoolingg carpooling) {
        return carpoolingRepository.save(carpooling);
    }

    @Override
    public Carpoolingg saveCarpooling(Carpoolingg carpooling) {
        return carpoolingRepository.save(carpooling);
    }
    @Override
    public Carpoolingg updateCarpooling(Carpoolingg carpooling) {
        return carpoolingRepository.save(carpooling);
    }
    @Override
    public List<Carpoolingg> retrieveAllCarpooling() {
        return carpoolingRepository.findAll();
    }
    @Override
    public Carpoolingg retrieveCarpooling(int id_anno_cov) {
        return carpoolingRepository.findById(id_anno_cov).orElse(null);
    }
    @Override
    public void remooveCarpooling(int id_anno_cov) {
        carpoolingRepository.deleteById(id_anno_cov);
    }


    public void reservation(Long idChercheur, Integer idCarpooling){
        Carpoolingg  carpoolingg= carpoolingRepository.findById(idCarpooling).get();
        User chercheur=userRepository.findById(idChercheur).get();
        if(carpoolingg.getChercheurs()!=null){
            carpoolingg.getChercheurs().add(chercheur);
        }else{
            List<User> users= new ArrayList<>();
            users.add(chercheur);
            carpoolingg.setChercheurs(users);
        }
        carpoolingg= carpoolingRepository.save(carpoolingg);

        if(chercheur.getCarpoolinggs()!=null){
            chercheur.getCarpoolinggs().add(carpoolingg);
        }else {
            Set<Carpoolingg> carpoolinggs= new HashSet<>();
            carpoolinggs.add(carpoolingg);
            chercheur.setCarpoolinggs(carpoolinggs);
        }
        userRepository.save(chercheur);
    }

    public List<Carpoolingg> searchCarpoolingsByDestinationAndLieuDepartAndHeureDepart(String destination, String lieuDepart, Date heureDepart) {
        // Définissez une heure de départ minimale (heureDepart - 1 heure)
        Calendar cal = Calendar.getInstance();
        cal.setTime(heureDepart);
        cal.add(Calendar.HOUR, -1); // Soustraire 1 heure de l'heure de départ
        Date heureDepartMin = cal.getTime();

        // Définissez une heure de départ maximale (heureDepart + 1 heure)
        cal.setTime(heureDepart);
        cal.add(Calendar.HOUR, 1); // Ajouter 1 heure à l'heure de départ
        Date heureDepartMax = cal.getTime();

        // Recherchez les covoiturages en fonction de la destination, du lieu de départ et de l'heure de départ
        return carpoolingRepository.findByDestinationAndLieuDepartAndHeureDepartBetween(destination, lieuDepart, heureDepartMin, heureDepartMax);
    }

    @Override
    public Carpoolingg getCarpoolingDetails(int id_anno_cov) {
        return carpoolingRepository.findById(id_anno_cov).orElse(null);
    }
    /*
    @Override
    public void setStatusOnHold(int id_anno_cov) {
        Carpooling carpooling= carpoolingRepository.findById(id_anno_cov).orElse(null);
        carpooling.setStatus(Status.ONHOLD);
        carpoolingRepository.save(carpooling);
    }*/

    @Override
    public void bookCarpooling(int id_anno_cov) {
        Carpoolingg carpooling = carpoolingRepository.findById(id_anno_cov).orElse(null);
        carpooling.setNbrPlaceDisponibles(carpooling.getNbrPlaceDisponibles() - 1);
        carpoolingRepository.save(carpooling);
    }

    @Override
    public void acceptUserForCarpooling(int carpoolingId, Long userId) {
        Carpoolingg carpooling = carpoolingRepository.findById(carpoolingId).orElse(null);
        User chercheur = userRepository.findById(userId).orElse(null);

        // Ajouter le chercheur à la liste des utilisateurs confirmés pour ce covoiturage
        carpooling.getUtilisateursConfirmes().add(chercheur);
        // Supprimer le chercheur de la liste des chercheurs pour ce covoiturage
        carpooling.getChercheurs().remove(chercheur);
        carpooling.setNbrPlaceDisponibles(carpooling.getNbrPlaceDisponibles() - 1);
        carpoolingRepository.save(carpooling);

    }
    @Override
    public void refuseUserForCarpooling(int carpoolingId, Long userId) {
        Carpoolingg carpooling = carpoolingRepository.findById(carpoolingId).orElse(null);
        User chercheur = userRepository.findById(userId).orElse(null);
        carpooling.getChercheurs().remove(chercheur);
        carpoolingRepository.save(carpooling);
    }

    @Override
    public int countChercheursForCarpooling(int carpoolingId) {
        return carpoolingRepository.countChercheursForCarpooling(carpoolingId);
    }

    @Override
    public int countAcceptedForCarpooling(int carpoolingId) {
        return carpoolingRepository.countAcceptedForCarpooling(carpoolingId);
    }

    @Scheduled(fixedRate = 60000)
    public void moveCarpoolingsToHistory() {
        List<Carpoolingg> carpoolings = carpoolingRepository.findExpiredOrFullCarpoolings(new Date());
        for (Carpoolingg carpooling : carpoolings) {
            CarpoolingHistory history = new CarpoolingHistory();

            history.setDestination(carpooling.getDestination());
            history.setHeureDepart(carpooling.getHeureDepart());
            history.setLieuDepart(carpooling.getLieuDepart());
            history.setNbrPlaceDisponibles(carpooling.getNbrPlaceDisponibles());
            history.setMontantContribution(carpooling.getMontantContribution());

            history.setUtilisateursConfirmesH(carpooling.getUtilisateursConfirmes());


            carpoolingHistoryRepository.save(history);
            carpoolingRepository.delete(carpooling);
        }
    }

    @Override
    public List<CarpoolingHistory> retrieveAllHistory() {
        return carpoolingHistoryRepository.findAll();
    }

    @Override
    public String sendSMS(int id_user) {
        return null;
    }


    private final String FIXED_SMS_MESSAGE = "Check up your reservation";
    @Value("${TWILIO_ACCOUNT_SID}")
    String ACCOUNT_SID;

    @Value("${TWILIO_AUTH_TOKEN}")
    String AUTH_TOKEN;

    @Value("${TWILIO_OUTGOING_SMS_NUMBER}")
    String OUTGOING_SMS_NUMBER;

//    @PostConstruct
//    private void setup(){
//        Twilio.init(ACCOUNT_SID,AUTH_TOKEN);
//    }

//    @Override
//    public String sendSMS(int id_user) {
//        User user =userRepository.findById(id_user).orElse(null);
//        String phoneNumber = user.getPhoneNumber();
//        Message message= Message.creator(
//                new PhoneNumber(phoneNumber),
//                new PhoneNumber(OUTGOING_SMS_NUMBER),
//                FIXED_SMS_MESSAGE).create();
//
//        return message.getStatus().toString();
//    }


    @Override
    public float calculateAverageRatingForCarpooling(Carpoolingg carpooling) {
        // Récupérer tous les enregistrements de l'historique de covoiturage pour l'utilisateur du covoiturage spécifié
        List<CarpoolingHistory> userCarpoolingHistory = carpoolingHistoryService.getAllCarpoolingHistoryForUser(carpooling.getUser());

        int totalRating = 0;
        int numberOfCarpoolings = 0;

        // Parcourir chaque enregistrement de l'historique de covoiturage pour l'utilisateur
        for (CarpoolingHistory history : userCarpoolingHistory) {

                // Ajouter le rating de ce covoiturage à l'accumulateur
                totalRating += history.getRating();
                numberOfCarpoolings++;
        }

        // Si l'utilisateur a participé à au moins un covoiturage, calculer la moyenne
        if (numberOfCarpoolings > 0) {
            return (float) totalRating / numberOfCarpoolings;
        } else {
            return 0;
        }
    }

    @Override
    public boolean updateRating(int carpoolingId, int rating) {
        Carpoolingg carpooling = carpoolingRepository.findById(carpoolingId).orElse(null);

        int existingRating = carpooling.getRating();

        int updatedRating = (existingRating + rating) / 2;

        carpooling.setRating(updatedRating);
        carpoolingRepository.save(carpooling);
        return true;
    }


    private List<SearchRequest> searchRequests = new ArrayList<>();

    public void addSearchRequest(SearchRequest request) {
        searchRequests.add(request);
    }

    /*@Scheduled(fixedRate = 60000) // S'exécute toutes les 60 secondes
    public void checkForMatchingCarpoolings() {
        // Supposons que vous ayez un dépôt pour rechercher des covoiturages
        List<Carpooling> allCarpoolings = carpoolingRepository.findAll(); // Modifier selon votre contexte

        for (SearchRequest request : searchRequests) {
            List<Carpooling> matchingCarpoolings = allCarpoolings.stream()
                    .filter(c ->
                            c.getDestination().equals(request.getDestination()) &&
                                    c.getHeureDepart().equals(request.getHeureDepart()) &&
                                    c.getLieuDepart().equals(request.getLieuDepart())
                    )
                    .collect(Collectors.toList());

            if (!matchingCarpoolings.isEmpty()) {
                // Faites quelque chose avec les covoiturages correspondants, comme envoyer une notification
                System.out.println("Carpoolings found for request: " + request);
            }
        }
    }*/
    @Scheduled(fixedRate = 30000) // S'exécute toutes les 60 secondes
    public void checkForMatchingCarpoolings() {
        List<Carpoolingg> allCarpoolings = carpoolingRepository.findAll();

        Iterator<SearchRequest> iterator = searchRequests.iterator(); // Utilisation d'un `Iterator`

        while (iterator.hasNext()) {
            SearchRequest request = iterator.next(); // Prendre le prochain élément
            Date heureDepartMin = addHours(request.getHeureDepart(), -1); // Moins 1 heure
            Date heureDepartMax = addHours(request.getHeureDepart(), 1); // Plus 1 heure

            List<Carpoolingg> matchingCarpoolings = allCarpoolings.stream()
                    .filter(c ->
                            c.getDestination().equals(request.getDestination()) &&
                                    c.getLieuDepart().equals(request.getLieuDepart()) &&
                                    c.getHeureDepart().after(heureDepartMin) &&
                                    c.getHeureDepart().before(heureDepartMax)
                    )
                    .collect(Collectors.toList());

            if (!matchingCarpoolings.isEmpty()) {
                // Envoyer un e-mail lorsqu'un covoiturage correspondant est trouvé
                emailService.sendCarpoolingFoundEmail(
                        "chaymab.salah1@gmail.com",
                        "Carpooling found!",
                        "A carpooling has been found matching your search criteria."
                );

                // Supprimer le `SearchRequest` après l'envoi de l'e-mail
                iterator.remove();
            }
        }
    }

    private Date addHours(Date date, int hours) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.HOUR, hours);
        return cal.getTime();
    }
}
