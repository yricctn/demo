package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "lesson")
public class lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idLesson;

    private String title;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime finishTime;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private teacher objTeacher;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private student objStudent;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private course objCourses;

    public lesson() {}

    public lesson(Integer idLesson, String title, LocalDate date,
                  LocalTime startTime, LocalTime finishTime) {
        this.idLesson = idLesson;
        this.title = title;
        this.date = date;
        this.startTime = startTime;
        this.finishTime = finishTime;
    }

    public Integer getIdLesson() { return idLesson; }
    public void setIdLesson(Integer idLesson) { this.idLesson = idLesson; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getFinishTime() { return finishTime; }
    public void setFinishTime(LocalTime finishTime) { this.finishTime = finishTime; }

    public teacher getObjTeacher() { return objTeacher; }
    public void setObjTeacher(teacher objTeacher) { this.objTeacher = objTeacher; }

    public student getObjStudent() { return objStudent; }
    public void setObjStudent(student objStudent) { this.objStudent = objStudent; }

    public course getObjCourses() { return objCourses; }
    public void setObjCourses(course objCourses) { this.objCourses = objCourses; }

    @Override
    public String toString() {
        return "lesson{" +
                "idLesson=" + idLesson +
                ", title='" + title + '\'' +
                ", date=" + date +
                ", startTime=" + startTime +
                ", finishTime=" + finishTime +
                '}';
    }
}
