package com.coco.pibackend.Controller;


import com.coco.pibackend.Entity.Email;
import com.coco.pibackend.ServiceIMp.EmailServiceImpl;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;



@RequiredArgsConstructor
@Controller
@RequestMapping("/email")
public class EmailSendController {



    private final EmailServiceImpl emailService;

    @PostMapping("/send-with-attachment/{fileName}")
    public ResponseEntity<String> sendEmailWithAttachment(
            @PathVariable("fileName") String fileName,
            @RequestBody Email emailDetails
    ) {
        try {
            emailService.sendEmailWithAttachment(fileName, emailDetails);  // Appel du service avec le nom du fichier et les détails de l'e-mail
            return ResponseEntity.ok("E-mail envoyé avec succès.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur: " + e.getMessage());
        } catch (MessagingException | IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'envoi de l'e-mail.");
        }
    }




    @PostMapping("/send-with-attachment1/{fileName}")
    public ResponseEntity<String> sendEmailWithAttachment1(
            @PathVariable("fileName") String fileName,
            @RequestBody Email emailDetails
    ) {
        try {
            // Appel du service avec une adresse "from" fixe
            emailService.sendEmailWithAttachment1(fileName, emailDetails); // Appelle la méthode du service

            // Réponse en cas de succès
            return ResponseEntity.ok("E-mail envoyé avec succès.");
        } catch (IllegalArgumentException e) {
            // Réponse en cas de fichier non trouvé ou sans contenu
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur: " + e.getMessage());
        } catch (MessagingException | IOException e) {
            // Réponse en cas d'erreur d'envoi
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'envoi de l'e-mail.");
        }
    }
   /* @PostMapping("/send-with-attachment/{fileName}")
    public ResponseEntity<String> sendEmail(@PathVariable("fileName") String fileName) {
        try {
            emailService.sendEmailWithAttachment(fileName);  // Appel du service
            return ResponseEntity.ok("E-mail envoyé avec succès.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());  // Gérer le cas où le fichier n'est pas trouvé
        } catch (MessagingException | IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'envoi de l'e-mail.");
        }
    }*/






  /*  @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private TesttRepository testtRepository;

    @PostMapping("/send-with-attachment/{fileName}")
    public void sendEmailWithAttachment(@PathVariable("fileName") String fileName) throws MessagingException, IOException {
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("Le nom du fichier ne peut pas être vide.");
        }

        testt fileEntity = testtRepository.findByFileName1(fileName);

        if (fileEntity == null) {
            throw new IllegalArgumentException("Fichier non trouvé: " + fileName);
        }

        // Écrivez les données binaires dans un fichier temporaire
        File tempFile = null;
        FileOutputStream fos = null;
        try {
            tempFile = File.createTempFile("attachment-", ".tmp");
            fos = new FileOutputStream(tempFile);
            fos.write(fileEntity.getData());

            // Envoyez l'e-mail avec la pièce jointe
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setFrom("hcinbassem@gmail.com");
            helper.setTo("chaymab.salah1@gmail.com");
            helper.setSubject("Pièce jointe");
            helper.setText("Voici votre fichier en pièce jointe.");

            FileSystemResource resource = new FileSystemResource(tempFile);
            helper.addAttachment(resource.getFilename(), resource);

            javaMailSender.send(mimeMessage);
        } finally {
            // Supprimez le fichier temporaire après l'envoi de l'e-mail
            if (fos != null) {
                fos.close();
            }
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }*/


}
