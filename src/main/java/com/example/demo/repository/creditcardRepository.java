package com.example.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.course;
import com.example.demo.entity.creditcard;
import com.example.demo.entity.student;

public interface creditcardRepository extends JpaRepository<creditcard, Integer> {
    boolean existsByObjStudentAndObjCourse(student objStudent, course objCourse);

    List<creditcard> findByObjStudentAndObjCourse(student objStudent, course objCourse);
}