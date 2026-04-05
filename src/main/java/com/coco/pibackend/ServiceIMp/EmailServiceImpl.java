package com.coco.pibackend.ServiceIMp;


import com.coco.pibackend.Entity.Email;
import com.coco.pibackend.Entity.testt;
import com.coco.pibackend.Repo.TesttRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;

@Service
public class EmailServiceImpl {
    private final JavaMailSender javaMailSender;
    private final TesttRepository testtRepository;

    public EmailServiceImpl(JavaMailSender javaMailSender, TesttRepository testtRepository) {
        this.javaMailSender = javaMailSender;
        this.testtRepository = testtRepository;
    }

    public void sendCarpoolingFoundEmail(String to, String subject, String text) {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, false); // "false" pour pas de pièces jointes
            mimeMessageHelper.setFrom("mchalbi606@gmail.com");
            mimeMessageHelper.setTo(to);
            mimeMessageHelper.setText(text);
            mimeMessageHelper.setSubject(subject);

            javaMailSender.send(mimeMessage);
            System.out.println("Email sent to " + to);
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }


    private static final Logger LOGGER = Logger.getLogger(EmailServiceImpl.class.getName());

    public void sendEmailWithAttachment(String fileName, Email emailDetails) throws MessagingException, IOException {
        testt fileEntity = testtRepository.findByFileName1(fileName);

        if (fileEntity == null || fileEntity.getData() == null) {
            throw new IllegalArgumentException("Fichier non trouvé ou sans contenu: " + fileName);
        }

        File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);

        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(fileEntity.getData());  // Écrivez les données dans le fichier temporaire

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setFrom(emailDetails.getFrom());
            helper.setTo(emailDetails.getTo());
            helper.setSubject(emailDetails.getSubject());
            helper.setText(emailDetails.getText());

            FileSystemResource resource = new FileSystemResource(tempFile);
            helper.addAttachment(fileName, resource);

            javaMailSender.send(mimeMessage);

            LOGGER.info("E-mail envoyé avec succès.");
        } finally {
            if (tempFile.exists()) {
                tempFile.delete();
            }
        }
    }




    public void sendEmailWithAttachment1(String fileName, Email emailDetails) throws MessagingException, IOException {
        // Rechercher le fichier par nom
        testt fileEntity = testtRepository.findByFileName1(fileName);

        // Vérifier si le fichier existe et a du contenu
        if (fileEntity == null || fileEntity.getData() == null) {
            throw new IllegalArgumentException("Fichier non trouvé ou sans contenu: " + fileName);
        }

        // Créer un fichier temporaire
        File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);

        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(fileEntity.getData());  // Écrire les données dans le fichier temporaire

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            // Utiliser une adresse "from" fixe
            helper.setFrom("hcinbassem@gmail.com"); // Adresse "from" fixe
            helper.setTo(emailDetails.getTo());
            helper.setSubject(emailDetails.getSubject());
            helper.setText(emailDetails.getText());

            FileSystemResource resource = new FileSystemResource(tempFile);
            helper.addAttachment(fileName, resource); // Ajouter la pièce jointe

            // Envoyer l'e-mail
            javaMailSender.send(mimeMessage);

            LOGGER.info("E-mail envoyé avec succès.");
        } finally {
            if (tempFile.exists()) {
                tempFile.delete(); // Nettoyer le fichier temporaire
            }
        }
    }

   /* public void sendEmailWithAttachment(String fileName) throws MessagingException, IOException {
        testt fileEntity = testtRepository.findByFileName1(fileName);

        if (fileEntity == null || fileEntity.getData() == null) {
            throw new IllegalArgumentException("Fichier non trouvé ou sans contenu: " + fileName);
        }

        String fileExtension = getFileExtension(fileName);

        File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);  // Créez un fichier temporaire avec le nom correct

        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(fileEntity.getData());  // Écrivez les données dans le fichier temporaire

            LOGGER.info("Fichier écrit avec succès: " + tempFile.getAbsolutePath());

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setFrom("hcinbassem@gmail.com");
            helper.setTo("chaymab.salah1@gmail.com");
            helper.setSubject("Fichier joint");
            helper.setText("Voici votre fichier en pièce jointe.");

            FileSystemResource resource = new FileSystemResource(tempFile);
            helper.addAttachment(fileName, resource);

            javaMailSender.send(mimeMessage);

            LOGGER.info("E-mail envoyé avec succès.");
        } finally {
            if (tempFile.exists()) {  // Supprimez le fichier temporaire
                tempFile.delete();
            }
        }
    }

    // Méthode pour obtenir l'extension d'un fichier
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        return (lastDot == -1) ? "" : fileName.substring(lastDot + 1);
    }

  /*  @PostConstruct
    public void sendEmailWithAttachment() throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);

        mimeMessageHelper.setFrom("hcinbassem@gmail.com");
        mimeMessageHelper.setTo("chaymab.salah1@gmail.com");
        mimeMessageHelper.setText("Hello, This is body");
        mimeMessageHelper.setSubject("This is a subject");

        FileSystemResource fileSystemResource = new FileSystemResource(new File("C:\\Users\\ZETA\\OneDrive\\Images\\Saved Pictures\\tulip.jpg"));

        mimeMessageHelper.addAttachment(Objects.requireNonNull(fileSystemResource.getFilename()),fileSystemResource);

        javaMailSender.send(mimeMessage);

        System.out.println("Mail sent to adarax.studio@gmail.com");
    }*/

   /* public void sendEmailWithAttachment(String fileName) throws MessagingException, IOException {
        testt fileEntity = testtRepository.findByFileName1(fileName);

        if (fileEntity == null) {
            throw new IllegalArgumentException("Fichier non trouvé: " + fileName);
        }

        // Créez un fichier temporaire pour l'attachement
        File tempFile = File.createTempFile("attachment-", ".tmp");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(fileEntity.getData()); // Écrivez les données dans le fichier temporaire
        }

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setFrom("hcinbassem@gmail.com");
        helper.setTo("chaymab.salah1@gmail.com");
        helper.setSubject("Pièce jointe");
        helper.setText("Voici votre fichier en pièce jointe.");

        // Ajoutez la pièce jointe
        FileSystemResource resource = new FileSystemResource(tempFile);
        helper.addAttachment(resource.getFilename(), resource);

        javaMailSender.send(mimeMessage);

        // Supprimez le fichier temporaire après l'envoi
        tempFile.delete();
    }

    @PostConstruct
    public void testSendEmailWithAttachment() {
        try {
            sendEmailWithAttachment("examen1.pdf"); // Exemple de fichier
        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }*/
}
