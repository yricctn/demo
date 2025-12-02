package com.example.demo.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.course;
import com.example.demo.entity.creditcard;
import com.example.demo.entity.digitalwallet;
import com.example.demo.entity.student;
import com.example.demo.service.courseService;
import com.example.demo.service.creditcardService;
import com.example.demo.service.digitalwalletService;
import com.example.demo.service.paymentService;
import com.example.demo.service.studentService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class paymentController {

    @Autowired
    private digitalwalletService digitalwalletService;

    @Autowired
    private creditcardService creditcardService;

    @Autowired
    private studentService studentService;

    @Autowired
    private courseService courseService;

    // ================= ADMIN =================
    @Controller
    @RequestMapping("/admin/payment")
    public static class AdminPaymentController {

        @Autowired
        private paymentService paymentService;

        @GetMapping
        public String paymentLog(Model model) {
            model.addAttribute("paymentList", paymentService.getAllPayment());
            return "paymentlog"; 
        }

        @PostMapping("/delete/{id}")
        public String deletePayment(@PathVariable("id") Integer id) {
            paymentService.deletePayment(id);
            return "redirect:/admin/payment";
        }
    }

    // ================= STUDENT =================
    @GetMapping("/student/payment")
    public String paymentPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("userId") == null ||
            !"student".equals(request.getSession().getAttribute("role"))) {
            return "redirect:/login";
        }

        List<course> courses = courseService.getAllcourses();
        model.addAttribute("courses", courses);

        return "payment";
    }

    @PostMapping("/student/payment")
    public String submitPayment(HttpServletRequest request,
                                @RequestParam("courseId") Integer courseId,
                                @RequestParam("paymentMethod") String paymentMethod,
                                @RequestParam("amount") double amount,
                                @RequestParam(required = false) String cardNumber,
                                @RequestParam(required = false) String cardHolderName,
                                @RequestParam(required = false) String walletId,
                                @RequestParam(required = false) String walletProvider,
                                Model model) {

        Integer studentId = (Integer) request.getSession().getAttribute("userId");
        student logStudent = studentService.getStudentById(studentId);
        course selectedCourse = courseService.getcourseById(courseId);

        boolean alreadyPaid = creditcardService.existsByStudentAndCourse(logStudent, selectedCourse)
                            || digitalwalletService.existsByStudentAndCourse(logStudent, selectedCourse);
        if (alreadyPaid) {
            model.addAttribute("error", "Anda sudah terdaftar di course " + selectedCourse.getNamecourse() +
                                        ", pembayaran gagal.");
            model.addAttribute("courses", courseService.getAllcourses());
            return "payment";
        }

        if (amount != selectedCourse.getPrice()) {
            model.addAttribute("error", "Jumlah pembayaran berbeda dengan harga course (" + selectedCourse.getPrice() + ")");
            model.addAttribute("courses", courseService.getAllcourses());
            return "payment";
        }
        if ("creditcard".equals(paymentMethod)) {
            creditcard cc = new creditcard(amount, new Date(), selectedCourse, logStudent, cardNumber, cardHolderName);
            creditcardService.addCreditcard(cc);
        } else if ("digitalwallet".equals(paymentMethod)) {
            digitalwallet dw = new digitalwallet(amount, new Date(), selectedCourse, logStudent, walletId, walletProvider);
            digitalwalletService.addDigitalwallet(dw);
        }

        return "redirect:/student";
    }
}