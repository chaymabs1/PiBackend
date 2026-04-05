package com.coco.pibackend.Repo;

import com.coco.pibackend.Entity.Course;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}