package com.sb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sb.entity.PassApplication;
import com.sb.entity.StudentDetails;
import com.sb.service.PassApplicationService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/pass")
public class PassApplicationController {

    @Autowired
    private PassApplicationService service;

    @GetMapping("/apply")
    public String applicationForm(Model model) {
        model.addAttribute("passApplication", new PassApplication());
        return "passApplication.html";
    }

    @PostMapping("/apply")
    public String submitApplication(@ModelAttribute PassApplication passApp,HttpSession session,Model model) {

        passApp.setStatus("Pending");
        passApp.setFee(1560);
        passApp.setRejectionReason(null);
        service.saveApplication(passApp);

        model.addAttribute("success", "Your details have been submitted successfully!");
        model.addAttribute("passApp", passApp);
        return "passStatus.html";
    }

    @GetMapping("/status")
    public String viewStatus(HttpSession session, Model model) {
        StudentDetails student = (StudentDetails) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/student/login";
        }

        PassApplication passApp = service.findByEmail(student.getEmail());
        model.addAttribute("passApp", passApp);
        return "passStatus.html";
    }

    @GetMapping("/epass")
    public String viewEPass(HttpSession session, Model model) {
        StudentDetails student = (StudentDetails) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/student/login";
        }

        PassApplication passApp = service.findByEmail(student.getEmail());
        if (passApp == null || !"Approved".equalsIgnoreCase(passApp.getStatus())) {
            return "redirect:/pass/status";
        }

        model.addAttribute("passApp", passApp);
        return "epassCard.html";
    }

    @GetMapping("/reapply")
    public String reapplyForm(HttpSession session, Model model) {
        StudentDetails student = (StudentDetails) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/student/login";
        }

        PassApplication existingApp = service.findByEmail(student.getEmail());
        if (existingApp != null) {
            model.addAttribute("passApplication", existingApp);
        } else {
            model.addAttribute("passApplication", new PassApplication());
        }
        return "passApplication.html";
    }
}