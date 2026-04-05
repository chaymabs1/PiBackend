package com.coco.pibackend.ServiceIMp;


import com.coco.pibackend.Entity.testt;
import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Enum.TypeCourse;
import com.coco.pibackend.Repo.TesttRepository;
import com.coco.pibackend.Service.IFileUploadService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class FileUploadService implements IFileUploadService {
    private final Path rootDir = Paths.get("uploads");
    private final TesttRepository testtRepository;

    public FileUploadService(TesttRepository testtRepository) {
        this.testtRepository = testtRepository;
    }

    @Override
    public void init() {
        try {
            File tempDir = new File(rootDir.toUri());
            boolean dirExists = tempDir.exists();
            if (!dirExists) {
                Files.createDirectory(rootDir);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error creating directory");
        }
    }


    public void save(MultipartFile file, Option option, CourseEnum courseEnum, TypeCourse typeCourse) throws IOException {
        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        testt fileEntity = new testt();
        fileEntity.setFileName(fileName);

        fileEntity.setData(file.getBytes());

        fileEntity.setOption(option);
        fileEntity.setCourseEnum(courseEnum);
        fileEntity.setTypeCourse(typeCourse);
        fileEntity.setDateAdded(new Date());
        testtRepository.save(fileEntity);
    }

    @Override
    public Resource getFileByName(String fileName) {
        try {
            Path filePath = rootDir.resolve(fileName);
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read file");
            }
        } catch (MalformedURLException mal) {
            throw new RuntimeException("Error: " + mal.getMessage());
        }
    }

    @Override
    public void deleteAll() {
        FileSystemUtils.deleteRecursively(rootDir.toFile());
    }

    @Override
    public Stream<Path> loadAllFiles() {
        try {
            return Files.walk(this.rootDir, 1)
                    .filter(path -> !path.equals(this.rootDir))
                    .map(this.rootDir::relativize);
        } catch (IOException io) {
            throw new RuntimeException("Could not load files");

        }
    }

    public List<testt> getAllFiles() {
        return testtRepository.findAll();
    }

    public Optional<testt> getFileById(Long id) {
        return testtRepository.findById(id);
    }

    public List<testt> getAllByMatiere(CourseEnum matiere) {
        return testtRepository.findByCourseEnum(matiere);
    }

    public List<testt> getAllByMatiereAndTypeExam(CourseEnum matiere) {
        return testtRepository.findByCourseEnumAndTypeCourse(matiere, TypeCourse.EXAM);
    }

    public List<testt> getAllByMatiereAndTypeDS(CourseEnum matiere) {
        return testtRepository.findByCourseEnumAndTypeCourse(matiere, TypeCourse.DS);
    }

    public List<testt> getAllByMatiereAndTypeRESUME(CourseEnum matiere) {
        return testtRepository.findByCourseEnumAndTypeCourse(matiere, TypeCourse.RESUME);
    }

    @Override
    public void remooveFile(long id) {
        testtRepository.deleteById(id);
    }

    public testt updateFile(Long id, testt updatedFile) {
        return testtRepository.findById(id)
                .map(file -> {
                    // Mettre à jour les champs nécessaires
                    file.setOption(updatedFile.getOption());
                    file.setFileName(updatedFile.getFileName());
                    file.setTypeCourse(updatedFile.getTypeCourse());

                    return testtRepository.save(file);
                })
                .orElseThrow(() -> new RuntimeException("File not found"));
    }

    public void Update(Long fileId, MultipartFile file, Option option, CourseEnum courseEnum, TypeCourse typeCourse) throws IOException {


        testt existingFile = testtRepository.findById(fileId).orElse(null);

        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        existingFile.setFileName(fileName);
        existingFile.setData(file.getBytes());
        existingFile.setOption(option);
        existingFile.setCourseEnum(courseEnum);
        existingFile.setTypeCourse(typeCourse);
        existingFile.setDateAdded(new Date());

        testtRepository.save(existingFile);
    }

    public String getFileNameById(Long id) {
        testt testtEntity = testtRepository.findById(id).orElse(null);
        return testtEntity.getFileName(); // Retourner le nom du fichier
    }



}

