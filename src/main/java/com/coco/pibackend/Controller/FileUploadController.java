package com.coco.pibackend.Controller;

import com.coco.pibackend.Entity.FileResponse;
import com.coco.pibackend.Entity.FileResponseMessage;
import com.coco.pibackend.Entity.testt;
import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Enum.TypeCourse;
import com.coco.pibackend.Repo.TesttRepository;
import com.coco.pibackend.Service.IFileUploadService;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.OK;
@RestController
@RequiredArgsConstructor
@RequestMapping("/files")
public class FileUploadController {
    private final IFileUploadService fileUploadService;
    private final TesttRepository testtRepository;

    @DeleteMapping("/remove/{id}")
    public void remooveFile(@PathVariable("id") long id) {
        fileUploadService.remooveFile(id);
    }
    /*@PostMapping("/upload-files")
    public ResponseEntity<FileResponseMessage> uploadFiles(@RequestParam("file") MultipartFile[] files) {
        String message = null;
        try {
            List<String> fileNames = new ArrayList<>();
            Arrays.stream(files).forEach(file -> {
                fileUploadService.save(file);
                fileNames.add(file.getOriginalFilename());
            });
            message = "File(s) uploaded successfully " + fileNames;
            return ResponseEntity.status(OK).body(new FileResponseMessage(message));
        } catch (Exception e) {
            return ResponseEntity.status(EXPECTATION_FAILED).body(new FileResponseMessage(e.getMessage()));
        }
    }*/
   /* @PostMapping("/upload-files")
    public ResponseEntity<FileResponseMessage> uploadFiles(@RequestParam("file") MultipartFile[] files) {
        try {
            for (MultipartFile file : files) {
                fileUploadService.save(file);
            }
            String message = "File(s) uploaded successfully";
            return ResponseEntity.ok(new FileResponseMessage(message));
        } catch (IOException e) {
            String errorMessage = "Failed to upload files: " + e.getMessage();
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new FileResponseMessage(errorMessage));
        }
    }*/
   /* @PostMapping("/upload-files")
    public ResponseEntity<FileResponseMessage> uploadFiles(@RequestParam("file") MultipartFile[] files, @RequestParam("examen") String examen) {
        try {
            // Utilisez la valeur de l'attribut "examen" ici
            for (MultipartFile file : files) {
                fileUploadService.save(file);
            }
            String message = "File(s) uploaded successfully";
            return ResponseEntity.ok(new FileResponseMessage(message));
        } catch (IOException e) {
            String errorMessage = "Failed to upload files: " + e.getMessage();
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new FileResponseMessage(errorMessage));
        }
    }*/
    @PostMapping("/upload-files")
    public ResponseEntity<FileResponseMessage> uploadFiles(@RequestParam("file") MultipartFile[] files,
                                                           @RequestParam("option") Option option, @RequestParam("courseEnum") CourseEnum courseEnum, @RequestParam("typeCourse") TypeCourse typeCourse) {
        try {
            for (MultipartFile file : files) {
                fileUploadService.save(file, option, courseEnum, typeCourse);
            }
            String message = "File(s) uploaded successfully";
            return ResponseEntity.ok(new FileResponseMessage(message));
        } catch (IOException e) {
            String errorMessage = "Failed to upload files: " + e.getMessage();
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new FileResponseMessage(errorMessage));
        }
    }


    @GetMapping("/file/{fileName}")
    public ResponseEntity<Resource> getFileByName(@PathVariable String fileName) {
        Resource resource = fileUploadService.getFileByName(fileName);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filaName=\"" + resource.getFilename() + "\"").body(resource);
    }

    @GetMapping("/all-files")
    public ResponseEntity<List<FileResponse>> loadAllFiles() {
        List<FileResponse> files = fileUploadService.loadAllFiles()
                .map(path -> {
                    String fileName = path.getFileName().toString();
                    String url = MvcUriComponentsBuilder
                            .fromMethodName(FileUploadController.class,
                                    "getFileByName",
                                    path.getFileName().toString()).build().toString();
                    return new FileResponse(fileName, url);
                }).toList();
        return ResponseEntity.status(OK).body(files);
    }

    @GetMapping("/getAllFiles")
    public ResponseEntity<List<testt>> getAllFiles() {
        List<testt> files = fileUploadService.getAllFiles();
        return ResponseEntity.ok(files);
    }
    @GetMapping("/content/{fileId}")
    public ResponseEntity<String> getFileContent(@PathVariable Long fileId) {
        Optional<testt> fileOptional = fileUploadService.getFileById(fileId);
        if (fileOptional.isPresent()) {
            testt file = fileOptional.get();
            byte[] fileData = file.getData();
            String content = new String(fileData, StandardCharsets.UTF_8);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN); // Définir le type de contenu comme texte brut
            return new ResponseEntity<>(content, headers, HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }



    }

    @GetMapping("/files/{fileName}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String fileName) {
        Optional<testt> fileOptional = testtRepository.findByFileName(fileName);

        if (fileOptional.isPresent()) {
            testt fileEntity = fileOptional.get();
            byte[] data = fileEntity.getData();

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header("Content-Disposition", "attachment; filename=\"" + fileName + "\"")
                    .body(data);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

    }

    @GetMapping("/content1/{fileId}")
    public ResponseEntity<byte[]> getFileContent1(@PathVariable Long fileId) {
        Optional<testt> fileOptional = fileUploadService.getFileById(fileId);
        if (fileOptional.isPresent()) {
            testt file = fileOptional.get();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM); // Set the content type to application/octet-stream for generic binary files
            headers.setContentDisposition(ContentDisposition.builder("inline").filename(file.getFileName()).build()); // Set the filename in the content disposition header
            return new ResponseEntity<>(file.getData(), headers, HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{matiere}")
    public ResponseEntity<List<testt>> getAllByMatiere(@PathVariable("matiere") CourseEnum matiere) {
        List<testt> testts = fileUploadService.getAllByMatiere(matiere);
        return ResponseEntity.ok().body(testts);
    }

    @GetMapping("/getExam/{matiere}")
    public ResponseEntity<List<testt>> getAllByMatiereAndTypeEXAM(@PathVariable("matiere") CourseEnum matiere) {
        List<testt> testts = fileUploadService.getAllByMatiereAndTypeExam(matiere);
        return ResponseEntity.ok().body(testts);
    }
    @GetMapping("/getDS/{matiere}")
    public ResponseEntity<List<testt>> getAllByMatiereAndTypeDS(@PathVariable("matiere") CourseEnum matiere) {
        List<testt> testts = fileUploadService.getAllByMatiereAndTypeDS(matiere);
        return ResponseEntity.ok().body(testts);
    }
    @GetMapping("/getRESUME/{matiere}")
    public ResponseEntity<List<testt>> getAllByMatiereAndTypeRESUME(@PathVariable("matiere") CourseEnum matiere) {
        List<testt> testts = fileUploadService.getAllByMatiereAndTypeRESUME(matiere);
        return ResponseEntity.ok().body(testts);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateFile(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestParam("option") Option option,
            @RequestParam("courseEnum") CourseEnum courseEnum,
            @RequestParam("typeCourse") TypeCourse typeCourse) {

        try {
            fileUploadService.Update(id, file, option, courseEnum, typeCourse);
            return ResponseEntity.ok("File updated successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error updating file: " + e.getMessage());
        }
    }

    @GetMapping("/fileName/{id}")
    public ResponseEntity<String> getFileNameById(@PathVariable("id") Long id) {

            String fileName = fileUploadService.getFileNameById(id);
            return ResponseEntity.ok(fileName);

    }
    @GetMapping("/filee/{id}")
    public ResponseEntity<testt> getFileById1(@PathVariable("id") Long id) {
        Optional<testt> file = fileUploadService.getFileById(id);

        if (file.isPresent()) {
            return ResponseEntity.ok(file.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
