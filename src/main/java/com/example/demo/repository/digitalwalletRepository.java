package com.example.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.course;
import com.example.demo.entity.digitalwallet;
import com.example.demo.entity.student;

public interface digitalwalletRepository extends JpaRepository<digitalwallet, Integer> {
    boolean existsByObjStudentAndObjCourse(student objStudent, course objCourse);
    List<digitalwallet> findByObjStudentAndObjCourse(student objStudent, course objCourse);
}
