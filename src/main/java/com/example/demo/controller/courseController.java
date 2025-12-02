package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.course;
import com.example.demo.entity.online;
import com.example.demo.entity.offline;
import com.example.demo.entity.teacher;

import com.example.demo.repository.onlineRepository;
import com.example.demo.repository.courseRepository;
import com.example.demo.repository.offlineRepository;
import com.example.demo.repository.teacherRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/course")
public class courseController {

    @Autowired
    private courseRepository courseRepo;

    @Autowired
    private onlineRepository onlineRepo;

    @Autowired
    private offlineRepository offlineRepo;

    @Autowired
    private teacherRepository teacherRepo;

    // ==================== LIST ====================
    @GetMapping("")
    public String listcourses(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";
        model.addAttribute("courses", courseRepo.findAll());
        return "course";
    }


    // ==================== ADD ====================
    @PostMapping("/add")
    public String addCourse(
            @RequestParam String type,
            @RequestParam String namecourse,
            @RequestParam double price,
            @RequestParam(required = false) String room,
            @RequestParam(required = false) String courseVid,
            @RequestParam(required = false) Integer teacherId,
            HttpSession session
    ) {
        if (!isAdmin(session)) return "redirect:/login";

        teacher t = teacherId != null ? teacherRepo.findById(teacherId).orElse(null) : null;

        if ("offline".equalsIgnoreCase(type)) {
            offline off = new offline(namecourse, price, room, t);
            offlineRepo.save(off);

        } else if ("online".equalsIgnoreCase(type)) {
            online on = new online(namecourse, price, courseVid, t);
            onlineRepo.save(on);
        }

        return "redirect:/course";
    }

    // ==================== EDIT ====================
    @GetMapping("/edit/{id}/{type}")
    public String openEditPage(
            @PathVariable Integer id,
            @PathVariable String type,
            Model model,
            HttpSession session
    ) {
        if (!isAdmin(session)) return "redirect:/login";

        course c = getCourseByType(id, type);
        if (c == null) return "redirect:/course?error=notfound";

        model.addAttribute("course", c);
        model.addAttribute("type", type);
        model.addAttribute("teachers", teacherRepo.findAll());

        return "courseedit";
    }

    @PostMapping("/edit/{id}")
    public String saveEdit(
            @PathVariable Integer id,
            @RequestParam String type,
            @RequestParam String namecourse,
            @RequestParam double price,
            @RequestParam(required = false) String room,
            @RequestParam(required = false) String courseVid,
            @RequestParam(required = false) Integer teacherId,
            HttpSession session
    ) {
        if (!isAdmin(session)) return "redirect:/login";

        teacher t = teacherId != null ? teacherRepo.findById(teacherId).orElse(null) : null;

        if ("offline".equals(type)) {
            offline off = offlineRepo.findById(id).orElse(null);
            if (off == null) return "redirect:/course?error=notfound";

            off.setNamecourse(namecourse);
            off.setPrice(price);
            off.setRoom(room);
            off.setObjTeacher(t);
            offlineRepo.save(off);

        } else if ("online".equals(type)) {
            online on = onlineRepo.findById(id).orElse(null);
            if (on == null) return "redirect:/course?error=notfound";

            on.setNamecourse(namecourse);
            on.setPrice(price);
            on.setCourseVid(courseVid);
            on.setObjTeacher(t);
            onlineRepo.save(on);
        }

        return "redirect:/course";
    }

    // ================ ASSIGN COURSE ====================
    @PostMapping("/teacher/assign-course")
    public String assignCourse(@RequestParam Integer courseId, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null || !"teacher".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        teacher t = teacherRepo.findById(userId).orElse(null);
        course c = courseRepo.findById(courseId).orElse(null);

        if (c != null && t != null) {
            c.setObjTeacher(t);
            courseRepo.save(c);
        }

        return "redirect:/teacher";
    }

    // ==================== DELETE ====================
    @PostMapping("/delete")
    public String deleteCourse(
            @RequestParam Integer id,
            @RequestParam String type,
            HttpSession session
    ) {
        if (!isAdmin(session)) return "redirect:/login";

        if ("offline".equals(type)) {
            offlineRepo.deleteById(id);
        } else if ("online".equals(type)) {
            onlineRepo.deleteById(id);
        }

        return "redirect:/course";
    }

    // ==================== DETAIL ====================
    @GetMapping("/{id}/{type}")
    public String detail(
            @PathVariable Integer id,
            @PathVariable String type,
            Model model,
            HttpSession session
    ) {
        if (!isAdmin(session)) return "redirect:/login";

        course c = getCourseByType(id, type);
        if (c == null) return "redirect:/course?error=notfound";

        model.addAttribute("c", c);
        model.addAttribute("type", type);
        return "course_detail";
    }

    // ==================== HELPER ====================
    private course getCourseByType(Integer id, String type) {
        if ("offline".equals(type)) return offlineRepo.findById(id).orElse(null);
        if ("online".equals(type)) return onlineRepo.findById(id).orElse(null);
        return null;
    }

    private boolean isAdmin(HttpSession session) {
        return "admin".equals(session.getAttribute("role"));
    }
}
