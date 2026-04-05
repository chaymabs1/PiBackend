package com.coco.pibackend.ServiceIMp;


import com.coco.pibackend.Entity.testt;
import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Repo.TesttRepository;
import com.coco.pibackend.Service.ITestServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service

@RequiredArgsConstructor
public class TestServicesImpl implements ITestServices {
    private final TesttRepository testtRepository;

    public ResponseEntity<List<CourseEnum>> getMatieresByOptionName(Option option) {
        List<testt> testts = testtRepository.findByOption(option);

        // Utiliser un ensemble pour filtrer les doublons de CourseEnum
        Set<CourseEnum> uniqueMatieres = new HashSet<>();
        for (testt testt : testts) {
            uniqueMatieres.add(testt.getCourseEnum());
        }

        // Convertir l'ensemble en une liste
        List<CourseEnum> matieres = uniqueMatieres.stream().collect(Collectors.toList());

        return ResponseEntity.ok().body(matieres);
    }
}
