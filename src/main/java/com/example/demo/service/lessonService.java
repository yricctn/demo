package com.example.demo.service;

import com.example.demo.entity.lesson;
import com.example.demo.repository.lessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class lessonService {

    @Autowired
    private lessonRepository lessonRepo;

    public List<lesson> getAllLessons() {
        return lessonRepo.findAll();
    }

    public lesson getLessonById(Integer id) {
        return lessonRepo.findById(id).orElse(null);
    }

    public lesson saveLesson(lesson l) {
        return lessonRepo.save(l);
    }

    public boolean deleteLesson(Integer id) {
        if (!lessonRepo.existsById(id)) {
            return false;
        }
        lessonRepo.deleteById(id);
        return true;
    }

    public List<lesson> getLessonsByTeacherId(Integer teacherId) {
        return lessonRepo.findByObjTeacher_Id(teacherId);
    }

    public List<lesson> getLessonsByStudentId(Integer studentId) {
        return lessonRepo.findByObjStudent_Id(studentId);
    }
}
