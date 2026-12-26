package com.sb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.sb.entity.StudentDetails;
import com.sb.repository.AnnouncementRepo;
import com.sb.service.StudentDetailsService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/student")
public class StudentDetailsController {
	@Autowired
	private StudentDetailsService service;
	@Autowired
	private AnnouncementRepo announcementRepo;
	
	
	@GetMapping("/")
	public ModelAndView welcomePage(ModelAndView mv) {
		
		mv.setViewName("welcomePage.html");
		return mv;
		
		
	}
	@GetMapping("/register")
	public String showRegisterPage() {
	    return "register";
	}

	@GetMapping("/login")
	public String showLoginPage() {
	    return "login";
	}
	
	@PostMapping("/registration")
	public String studentRegistration(@ModelAttribute StudentDetails student, Model model) {

	    if (student.getPassword() == null || !student.getPassword().equals(student.getConfirmPassword())) {
	        model.addAttribute("error", "Password and Confirm Password do not match!");
	        model.addAttribute("student", student);
	        return "welcomePage.html";
	    }

	    student.setRole("USER");
	    service.studentRegistration(student);
	    model.addAttribute("student", "Student Registration");

	    return "login.html";
	}
	@PostMapping("/login")
    public String loginStudent(@RequestParam("email") String email,@RequestParam("password") String password,Model model,HttpSession session) {

        StudentDetails student = service.findByEmail(email);

        if (student == null || !student.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid credentials! Email or password does not match.");
            return "login";
        }
        if ("ADMIN".equalsIgnoreCase(student.getRole())) {
            return "redirect:/admin/dashboard";
        }
        session.setAttribute("loggedInStudent", student);

        model.addAttribute("student", student);
        model.addAttribute("latestUpdate", announcementRepo.findTopByOrderByIdDesc());
        return "studentDashboard.html";
    }


}
