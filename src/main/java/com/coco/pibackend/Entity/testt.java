package com.coco.pibackend.Entity;

import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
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
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class testt implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Option option;

    @Enumerated(EnumType.STRING)
    private CourseEnum courseEnum;

    @Enumerated(EnumType.STRING)
    private TypeCourse typeCourse;

    private String fileName;

    @Lob
    @Column(length = 999999999)
    private byte[] data;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateAdded;
}
