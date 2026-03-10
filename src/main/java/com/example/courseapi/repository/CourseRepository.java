package com.example.courseapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.courseapi.entity.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitle(String title);
}