package com.coco.pibackend.Repo;

import com.coco.pibackend.Entity.testt;

import com.coco.pibackend.Enum.CourseEnum;
import com.coco.pibackend.Enum.Option;
import com.coco.pibackend.Enum.TypeCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TesttRepository extends JpaRepository<testt, Long> {
    Optional<testt> findByFileName(String fileName);

    List<testt> findByOption(Option option);

    List<testt> findByCourseEnum(CourseEnum courseEnum);

    List<testt> findByCourseEnumAndTypeCourse(CourseEnum courseEnum, TypeCourse typeCourse);
    @Query("SELECT t FROM testt t WHERE t.fileName = :fileName")
    testt findByFileName1(@Param("fileName") String fileName);
}