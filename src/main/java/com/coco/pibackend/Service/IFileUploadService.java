package com.coco.pibackend.Service;


import com.coco.pibackend.Entity.testt;
import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Enum.TypeCourse;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public interface IFileUploadService {
    public void init();
    //public void save(MultipartFile file);
    void save(MultipartFile file, Option option, CourseEnum courcseEnum, TypeCourse typeCourse) throws IOException;
    void Update(Long fileId, MultipartFile file, Option option, CourseEnum courseEnum, TypeCourse typeCourse) throws IOException;
    Resource getFileByName(String fileName);
    public void deleteAll();
    Stream<Path> loadAllFiles();
    public List<testt> getAllFiles();
    public Optional<testt> getFileById(Long id);
    public List<testt> getAllByMatiere(CourseEnum matiere) ;
    public List<testt> getAllByMatiereAndTypeExam(CourseEnum matiere);
    public List<testt> getAllByMatiereAndTypeDS(CourseEnum matiere);
    public List<testt> getAllByMatiereAndTypeRESUME(CourseEnum matiere);
    void remooveFile(long id);
    public String getFileNameById(Long id);


}
