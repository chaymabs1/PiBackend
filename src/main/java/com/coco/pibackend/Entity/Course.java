package com.coco.pibackend.Entity;

import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.TypeCourse;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Course implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_course;

    /*@Enumerated(EnumType.STRING)
    private Option option;*/

    @Enumerated(EnumType.STRING)
    private CourseEnum courceEnum;

    @Enumerated(EnumType.STRING)
    private TypeCourse typeCourse;

    private Date dateEcheance;

    private String cheminFichierPDF;



}
