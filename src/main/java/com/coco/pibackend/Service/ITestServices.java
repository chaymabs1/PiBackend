package com.coco.pibackend.Service;


import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ITestServices {
    ResponseEntity<List<CourseEnum>> getMatieresByOptionName(Option option);
}
