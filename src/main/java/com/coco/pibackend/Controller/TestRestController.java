package com.coco.pibackend.Controller;

import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Service.ITestServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cours")
@RequiredArgsConstructor
public class TestRestController {

    private final ITestServices testServices;


    @GetMapping("/matieres/{option}")
    public ResponseEntity<List<CourseEnum>> getMatieresByOptionName(@PathVariable("option") Option option) {
        return testServices.getMatieresByOptionName(option);
    }
}
