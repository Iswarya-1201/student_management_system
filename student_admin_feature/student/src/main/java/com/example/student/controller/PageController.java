package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.entity.PersonalInformation;
import com.example.student.entity.EducationInformation;
import com.example.student.entity.ExtracurricularInformation;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    private final StudentService studentService;

    @Value("${app.admin.email:admin@gmail.com}")
    private String adminEmail;

    public PageController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home() { return "redirect:/login"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @PostMapping("/login")
    public String checkLogin(@RequestParam String email,
            @RequestParam String password, HttpSession session) {
        Student student = studentService.login(email, password);
        if (student != null) {
            session.setAttribute("studentId", student.getId());
            session.setAttribute("studentName", student.getFullName());

            if (student.getEmail().equalsIgnoreCase(adminEmail)) {
                session.setAttribute("role", "ADMIN");
                return "redirect:/admin/dashboard";
            }

            session.setAttribute("role", "STUDENT");
            return "redirect:/dashboard";
        }
        return "redirect:/login?error";
    }

    @GetMapping("/register")
    public String register() { return "register"; }

    @PostMapping("/register")
    public String saveStudent(@RequestParam String fullName,
            @RequestParam String email, @RequestParam String password) {
        if (!studentService.register(fullName, email, password)) {
            return "redirect:/register?exists";
        }
        return "redirect:/login?registered";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";

        model.addAttribute("studentName", session.getAttribute("studentName"));
        model.addAttribute("personal", studentService.getPersonalInformation(studentId).orElse(null));
        model.addAttribute("education", studentService.getEducationInformation(studentId).orElse(null));
        model.addAttribute("extracurricular", studentService.getExtracurricularInformation(studentId).orElse(null));
        return "dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("studentId") == null) return "redirect:/login";
        if (!"ADMIN".equals(session.getAttribute("role"))) return "redirect:/dashboard";

        List<Map<String, Object>> studentDetails = new ArrayList<>();
        int fullyCompletedCount = 0;

        for (Student student : studentService.getAllStudents()) {
            if (student.getEmail().equalsIgnoreCase(adminEmail)) continue;

            PersonalInformation personal = studentService.getPersonalInformation(student.getId()).orElse(null);
            EducationInformation education = studentService.getEducationInformation(student.getId()).orElse(null);
            ExtracurricularInformation extracurricular =
                    studentService.getExtracurricularInformation(student.getId()).orElse(null);

            boolean fullyCompleted = personal != null && education != null && extracurricular != null;
            if (fullyCompleted) fullyCompletedCount++;

            Map<String, Object> details = new HashMap<>();
            details.put("student", student);
            details.put("personal", personal);
            details.put("education", education);
            details.put("extracurricular", extracurricular);
            details.put("fullyCompleted", fullyCompleted);
            studentDetails.add(details);
        }

        model.addAttribute("studentDetails", studentDetails);
        model.addAttribute("fullyCompletedCount", fullyCompletedCount);
        model.addAttribute("studentCount", studentDetails.size());
        model.addAttribute("adminName", session.getAttribute("studentName"));
        return "admin-dashboard";
    }

    @GetMapping("/personal")
    public String personal(HttpSession session) {
        if (session.getAttribute("studentId") == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        return "personal";
    }

    @PostMapping("/personal")
    public String savePersonal(@ModelAttribute PersonalInformation information, HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.savePersonalInformation(studentId, information);
        return "redirect:/dashboard";
    }

    @GetMapping("/education")
    public String education(HttpSession session) {
        if (session.getAttribute("studentId") == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        return "education";
    }

    @PostMapping("/education")
    public String saveEducation(@ModelAttribute EducationInformation information, HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.saveEducationInformation(studentId, information);
        return "redirect:/dashboard";
    }

    @GetMapping("/extracurricular")
    public String extracurricular(HttpSession session) {
        if (session.getAttribute("studentId") == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        return "extracurricular";
    }

    @PostMapping("/extracurricular")
    public String saveExtracurricular(@ModelAttribute ExtracurricularInformation information, HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.saveExtracurricularInformation(studentId, information);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/personal")
    public String deletePersonal(HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.deletePersonalInformation(studentId);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/education")
    public String deleteEducation(HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.deleteEducationInformation(studentId);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/extracurricular")
    public String deleteExtracurricular(HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) return "redirect:/login";
        if ("ADMIN".equals(session.getAttribute("role"))) return "redirect:/admin/dashboard";
        studentService.deleteExtracurricularInformation(studentId);
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
