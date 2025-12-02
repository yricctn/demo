package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.offline;
import com.example.demo.entity.teacher;

public interface offlineRepository extends JpaRepository<offline, Integer> {
    List<offline> findByObjTeacher(teacher objTeacher);

}
