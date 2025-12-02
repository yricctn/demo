package com.example.demo.repository;

import com.example.demo.entity.lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface lessonRepository extends JpaRepository<lesson, Integer> {
    List<lesson> findByObjTeacher_Id(Integer teacherId);
    List<lesson> findByObjStudent_Id(Integer studentId);
}
