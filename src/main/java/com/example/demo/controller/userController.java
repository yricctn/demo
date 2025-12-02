package com.example.demo.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.lesson;
import com.example.demo.entity.offline;
import com.example.demo.entity.online;
import com.example.demo.entity.payment;
import com.example.demo.entity.student;
import com.example.demo.entity.teacher;
import com.example.demo.entity.user;
import com.example.demo.repository.offlineRepository;
import com.example.demo.repository.onlineRepository;
import com.example.demo.repository.studentRepository;
import com.example.demo.repository.teacherRepository;
import com.example.demo.repository.userRepository;
import com.example.demo.service.courseService;
import com.example.demo.service.lessonService;
import com.example.demo.service.paymentService;
import com.example.demo.service.studentService;
import com.example.demo.service.teacherService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("")
public class userController {

    @Autowired private userRepository userRepo;
    @Autowired private studentRepository studentRepo;
    @Autowired private teacherRepository teacherRepo;
    @Autowired private teacherService teacherService;
    @Autowired private courseService courseService;
    @Autowired private studentService studentService;
    @Autowired private lessonService lessonService;
    @Autowired private paymentService paymentService;
    @Autowired private onlineRepository onlineRepo;
    @Autowired private offlineRepository offlineRepo;

    // ==================== SIGNUP PAGE ====================
    @GetMapping("/signup")
    public String openSignupPage() {
        return "signup";
    }

    // ==================== LOGIN PAGE ====================
    @GetMapping("/login")
    public String openLoginPage() {
        return "login";
    }

    // ==================== SIGNUP STUDENT ====================
    @PostMapping("/signup/student")
    public String signupStudent(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam Integer level,
            Model model
    ) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords do not match.");
            return "signup";
        }

        student s = new student(name, email, username, password, level);
        s.signUp(); 
        userRepo.save(s);      
        studentRepo.save(s);   
        return "redirect:/login";
    }

    // ==================== SIGNUP TEACHER ====================
    @PostMapping("/signup/teacher")
    public String signupTeacher(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam String expertise,
            Model model
    ) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords do not match.");
            return "signup";
        }

        teacher t = new teacher(name, email, username, password, expertise);
        t.signUp(); 
        userRepo.save(t);      
        teacherRepo.save(t);   
        return "redirect:/login";
    }

    // ==================== LOGIN ====================
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session
    ) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("userId", 0);
            session.setAttribute("role", "admin");
            return "redirect:/admin";
        }

        user u = userRepo.findByUsername(username);
        if (u == null) return "redirect:/login?error=User not found";

        boolean success = u.login(username, password);
        if (!success) return "redirect:/login?error=Incorrect password";

        session.setAttribute("userId", u.getId());

        String role = u.getRole();
        session.setAttribute("role", role);

        if ("student".equals(role)) return "redirect:/student";
        if ("teacher".equals(role)) return "redirect:/teacher";


        return "redirect:/login?error=No role assigned";
    }
    // ==================== STUDENT HOME ====================
    @GetMapping("/student")
    public String studentHome(HttpSession session, Model model) {
        if (session.getAttribute("userId") == null || !"student".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        Integer userId = (Integer) session.getAttribute("userId");
        student s = studentRepo.findById(userId).orElse(null);

        List<payment> paymentList = paymentService.getPaymentsByStudent(userId);

        model.addAttribute("student", s);
        model.addAttribute("paymentList", paymentList);

        return "student";
    }


    // ==================== TEACHER HOME ====================
    @GetMapping("/teacher")
    public String teacherDashboard(HttpSession session, Model model) {
        Object teacherIdObj = session.getAttribute("userId");
        if (teacherIdObj == null) return "redirect:/login";

        teacher t = teacherService.getTeacherById((Integer) teacherIdObj);

        List<online> onlineCourses = onlineRepo.findByObjTeacher(t);
        List<offline> offlineCourses = offlineRepo.findByObjTeacher(t);

        model.addAttribute("teacher", t);
        model.addAttribute("onlineCourses", onlineCourses);
        model.addAttribute("offlineCourses", offlineCourses);

        return "teacher"; // teacher.html
    }

    // ==================== CREATE LESSON ====================
    @PostMapping("/teacher/create-lesson")
    public String createLesson(
            @RequestParam String title,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime finishTime,
            @RequestParam Integer studentId,
            HttpSession session
    ) {
        Object teacherIdObj = session.getAttribute("userId");
        if (teacherIdObj == null) return "redirect:/login";

        teacher teacher = teacherService.getTeacherById((Integer) teacherIdObj);
        student student = studentService.getStudentById(studentId);
        if (teacher == null || student == null) return "redirect:/teacher?error=notfound";

        lesson lesson = new lesson();
        lesson.setTitle(title);
        lesson.setDate(date);
        lesson.setStartTime(startTime);
        lesson.setFinishTime(finishTime);
        lesson.setObjTeacher(teacher);
        lesson.setObjStudent(student);

        lessonService.saveLesson(lesson);
        return "redirect:/teacher";
    }

    // ==================== STUDENT EDIT ====================
    @GetMapping("/student/edit")
    public String openStudentEdit(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null || !"student".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        student s = studentRepo.findById(userId).orElse(null);
        model.addAttribute("student", s);
        return "studentedit";
    }

    @PostMapping("/student/edit")
    public String saveStudentEdit(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam(required = false) MultipartFile profile,
            HttpSession session,
            Model model
    ) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null || !"student".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords do not match.");
            model.addAttribute("student", studentRepo.findById(userId).orElse(null));
            return "studentedit";
        }

        student s = studentRepo.findById(userId).orElse(null);
        if (s == null) return "redirect:/student";

        s.setName(name);
        s.setEmail(email);
        s.setUsername(username);
        s.setPassword(password);

        if (profile != null && !profile.isEmpty()) {
            try {
                String filename = profile.getOriginalFilename();
                String uploadDir = new File("src/main/resources/static/img").getAbsolutePath();
                File dest = new File(uploadDir, filename);
                profile.transferTo(dest);
                s.setProfile("/img/" + filename);
            } catch (IOException e) {
                model.addAttribute("errorMessage", "File upload failed. Please try again.");
                model.addAttribute("student", s);
                return "studentedit";
            }
        }

        studentRepo.save(s);
        return "redirect:/student";
    }

    // ==================== TEACHER EDIT ====================
    @GetMapping("/teacher/edit")
    public String openTeacherEdit(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null || !"teacher".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        teacher t = teacherRepo.findById(userId).orElse(null);
        model.addAttribute("teacher", t);
        return "teacheredit";
    }

    @PostMapping("/teacher/edit")
    public String saveTeacherEdit(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam String expertise,
            @RequestParam(required = false) MultipartFile profile,
            HttpSession session,
            Model model
    ) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null || !"teacher".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords do not match.");
            model.addAttribute("teacher", teacherRepo.findById(userId).orElse(null));
            return "teacheredit";
        }

        teacher t = teacherRepo.findById(userId).orElse(null);
        if (t == null) return "redirect:/teacher";

        t.setName(name);
        t.setEmail(email);
        t.setUsername(username);
        t.setPassword(password);
        t.setExpertise(expertise);

        if (profile != null && !profile.isEmpty()) {
            try {
                String filename = profile.getOriginalFilename();
                String uploadDir = new File("src/main/resources/static/img").getAbsolutePath();
                File dest = new File(uploadDir, filename);
                profile.transferTo(dest);
                t.setProfile("/img/" + filename);
            } catch (IOException e) {
                model.addAttribute("errorMessage", "File upload failed. Please try again.");
                model.addAttribute("teacher", t);
                return "teacheredit";
            }
        }

        teacherRepo.save(t);
        return "redirect:/teacher";
    }

    // ==================== ADMIN HOME ====================

    @GetMapping("/admin")
    public String adminHome(HttpSession session, Model model) {
        if (session.getAttribute("userId") == null || !"admin".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("teachers", teacherRepo.findAll());
        return "admin"; // admin.html
    }

    // ==================== ADMIN: DELETE USER ====================
    @PostMapping("/admin/delete")
    public String adminDeleteUser(
            @RequestParam Integer id,
            @RequestParam(required = false) String role,
            HttpSession session
    ) {
        if (session.getAttribute("userId") == null || !"admin".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        if (role != null) {
            if ("student".equalsIgnoreCase(role)) {
                if (studentRepo.existsById(id)) {
                    studentRepo.deleteById(id);
                }
            } else if ("teacher".equalsIgnoreCase(role)) {
                if (teacherRepo.existsById(id)) {
                    teacherRepo.deleteById(id);
                }
            }
        }

        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
        }

        return "redirect:/admin";
    }

    // ==================== ADMIN: EDIT STUDENT LEVEL ====================
    @PostMapping("/admin/edit-level")
    public String adminEditStudentLevel(
            @RequestParam Integer studentId,
            @RequestParam Integer newLevel,
            HttpSession session,
            Model model
    ) {
        if (session.getAttribute("userId") == null || !"admin".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        student s = studentRepo.findById(studentId).orElse(null);
        if (s == null) {
            return "redirect:/admin?error=Student not found";
        }

        s.setLevel(newLevel);
        studentRepo.save(s);

        return "redirect:/admin?success=Level updated";
    }

    // ==================== LOGOUT ====================
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ==================== DEFAULT ROOT ====================
    @GetMapping("/")
    public String redirectToSignup() {
        return "redirect:/signup";
    }

   // ==================== MAPPING TEACHER ====================
    @GetMapping("/setcourse")
    public String openAssignCoursePage(HttpSession session, Model model) {
        if (session.getAttribute("userId") == null || 
            !"teacher".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        model.addAttribute("courses", courseService.getAllcourses());
        return "setcourse";
    }

    @GetMapping("/lesson")
    public String openLessonPage(HttpSession session, Model model) {
        if (session.getAttribute("userId") == null || 
            !"teacher".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        model.addAttribute("students", studentService.getAllStudent());
        return "lesson"; 
    }

    // ==================== MAPPING ADMIN ====================
    @GetMapping("/paymentlog")
    public String paymentLog(HttpSession session, Model model) {
        // hanya admin yang boleh akses
        if (session.getAttribute("userId") == null || 
            !"admin".equals(session.getAttribute("role"))) {
            return "redirect:/login";
        }

        List<payment> paymentList = paymentService.getAllPayment();
        model.addAttribute("paymentList", paymentList);
        return "paymentlog"; 
    }


}
