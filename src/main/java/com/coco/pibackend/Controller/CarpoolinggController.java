package com.coco.pibackend.Controller;


import com.coco.pibackend.Entity.CarpoolingHistory;
import com.coco.pibackend.Entity.Carpoolingg;
import com.coco.pibackend.Entity.ImageModel;
import com.coco.pibackend.Entity.SearchRequest;
import com.coco.pibackend.Service.ICarpoolingHistoryService;
import com.coco.pibackend.Service.ICarpoolinggServices;
import com.coco.pibackend.ServiceIMp.CarpoolinggServicesImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/carpoolingg")
@RequiredArgsConstructor
public class CarpoolinggController {
    private final ICarpoolinggServices iCarpoolingServices;
    private final ICarpoolingHistoryService iCarpoolingHistoryService;
    private final CarpoolinggServicesImpl carpoolinggServices;

    @PostMapping("/add")
    public Carpoolingg addCarpooling(@RequestBody Carpoolingg carpooling) {
        return iCarpoolingServices.addCarpooling(carpooling);
    }
    @PutMapping("/update")
    public Carpoolingg updateCarpooling(@RequestBody Carpoolingg carpooling) {
        return iCarpoolingServices.addCarpooling(carpooling);
    }
    @GetMapping("/getAll")
    public List<Carpoolingg> retrieveAllCarpooling() {
        return iCarpoolingServices.retrieveAllCarpooling();
    }
    @GetMapping("/get/{idCarpooling}")
    public Carpoolingg retrieveCarpooling(@PathVariable("idCarpooling") int id_anno_cov) {
        return iCarpoolingServices.retrieveCarpooling(id_anno_cov);
    }
    @DeleteMapping("/del/{idcarp}")
    public void remooveCarpooling(@PathVariable("idcarp") int id_anno_cov) {
        iCarpoolingServices.remooveCarpooling(id_anno_cov);
    }

    @GetMapping("/reserver/{idChercheur}/{idCarpooling}")
    public void reservation(@PathVariable Long idChercheur,@PathVariable Integer idCarpooling){
        carpoolinggServices.reservation(idChercheur,idCarpooling);
    }

        @GetMapping("/carpoolings")
    public ResponseEntity<List<Carpoolingg>> searchCarpoolings(
            @RequestParam("destination") String destination,
            @RequestParam("lieuDepart") String lieuDepart,
            @RequestParam("heureDepart") String heureDepartString) {

        Date heureDepart = null;
        try {

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            heureDepart = dateFormat.parse(heureDepartString);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        List<Carpoolingg> carpools = iCarpoolingServices.searchCarpoolingsByDestinationAndLieuDepartAndHeureDepart(destination, lieuDepart, heureDepart);
        return ResponseEntity.ok(carpools);
    }

    @GetMapping("/details/{id_anno_cov}")
    public Carpoolingg getCarpoolingDetails(@PathVariable("id_anno_cov") int id_anno_cov) {
        return iCarpoolingServices.getCarpoolingDetails(id_anno_cov);
    }

    @PutMapping("/carpoolings/{id_ann}")
    public void bookCarpooling(@PathVariable("id_ann")int id_anno_cov) {
        iCarpoolingServices.bookCarpooling(id_anno_cov);
    }

    @PostMapping("/acceptUserForCarpooling/{carpoolingId}/{userId}")
    public void acceptUserForCarpooling(@PathVariable("carpoolingId") int carpoolingId, @PathVariable("userId") Long userId) {
        iCarpoolingServices.acceptUserForCarpooling(carpoolingId, userId);
    }

    @PostMapping("/refuseUser/{carpoolingId}/{userId}")
    public void refuseUserForCarpooling(@PathVariable("carpoolingId") int carpoolingId, @PathVariable("userId") Long userId) {
        iCarpoolingServices.refuseUserForCarpooling(carpoolingId,userId);
    }

    @GetMapping("/count/{carpoolingId}")
    public int countChercheursForCarpooling(@PathVariable("carpoolingId") int carpoolingId) {
        return iCarpoolingServices.countChercheursForCarpooling(carpoolingId);
    }

    @GetMapping("/countAccepted/{carpoolingId}")
    public int countAcceptedForCarpooling(@PathVariable("carpoolingId") int carpoolingId) {
        return iCarpoolingServices.countAcceptedForCarpooling(carpoolingId);
    }
    @GetMapping("getHistory")
    public List<CarpoolingHistory> retrieveAllHistory() {
        return iCarpoolingServices.retrieveAllHistory();
    }

    @GetMapping("/{carpoolingId}/rating")
    public ResponseEntity<Float> getCarpoolingRating(@PathVariable int carpoolingId) {
        // Récupérer le covoiturage à partir de l'ID
        Carpoolingg carpooling = iCarpoolingServices.retrieveCarpooling(carpoolingId);


        // Calculer le rating moyen pour ce covoiturage
        float averageRating = iCarpoolingServices.calculateAverageRatingForCarpooling(carpooling);

        // Retourner le rating sous forme de ResponseEntity
        return ResponseEntity.ok(averageRating);
    }

    @PutMapping("postRating/{carpoolingId}/{rating}")
    public boolean updateRating(@PathVariable("carpoolingId") int carpoolingId, @PathVariable("rating") int rating) {
       return iCarpoolingServices.updateRating(carpoolingId,rating);
    }

    @GetMapping("/totalSum")
    public double TotalGain(){
        return iCarpoolingHistoryService.TotalGain();
    }

    @GetMapping("WeekGain")
    public double GainsForWeek() {
        return iCarpoolingHistoryService.GainsForWeek();
    }
    @GetMapping("/monthSum")
    public double GainsForMonth() {
        return iCarpoolingHistoryService.GainsForMonth();
    }

    @GetMapping("/gainsAnneeUniversitaire")
    public ResponseEntity<List<Double>> getGainsAnneeUniversitaire() {
        List<Double> gains = iCarpoolingHistoryService.findGainsAnneeUniversitaire();
        return ResponseEntity.ok(gains);
    }
    @GetMapping("/totalGains")
    public double calculateGainsForUniversityYear() {
        return iCarpoolingHistoryService.calculateGainsForUniversityYear();
    }

    @PostMapping("/tell-me")
    public ResponseEntity<Void> tellMe(
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date heureDepart,
            @RequestParam String lieuDepart
    ) {
        iCarpoolingServices.addSearchRequest(new SearchRequest(destination, heureDepart, lieuDepart));
        return ResponseEntity.ok().build();
    }


    @PostMapping(value = {"/addd"},consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Carpoolingg addCarpooling(@RequestPart("product") Carpoolingg carpooling, @RequestPart("imageFile") MultipartFile[] file ){
        try {
            Set<ImageModel> imageModelSet = uploadImage(file);
            carpooling.setImageModels(imageModelSet);
            return iCarpoolingServices.saveCarpooling(carpooling);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public Set<ImageModel> uploadImage(MultipartFile[] multipartFiles) throws IOException {

        Set<ImageModel> imageModels=new HashSet<>();
        for(MultipartFile file:multipartFiles){
            String fileName = StringUtils.cleanPath(file.getOriginalFilename());
            ImageModel imageModel = new ImageModel();
            imageModel.setFilePath("C:\\xampp\\htdocs\\Carpooling\\" + fileName); // Utilisation du chemin souhaité
            imageModel.setBytes(file.getBytes());

            // Sauvegarder physiquement le fichier sur le système de fichiers
            saveImageToFileSystem(file, fileName);
            imageModels.add( imageModel);
        }
        return imageModels;
    }
    public void saveImageToFileSystem(MultipartFile file, String fileName) throws IOException {
        String uploadDir = "C:\\xampp\\htdocs\\Carpooling\\"; // Chemin vers le dossier de destination

        // Créer le dossier s'il n'existe pas déjà
        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);

        // Écrire le fichier sur le système de fichiers
        Path filePath = uploadPath.resolve(fileName);
        Files.write(filePath, file.getBytes());
    }
    }
