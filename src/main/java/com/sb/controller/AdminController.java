package com.sb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sb.entity.Announcement;
import com.sb.entity.PassApplication;
import com.sb.repository.AnnouncementRepo;
import com.sb.service.PassApplicationService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PassApplicationService passService;

    @Autowired
    private AnnouncementRepo announcementRepo;

    @GetMapping("/")
    public String adminHere() {
        return "redirect:/student/login";
    }

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("applications", passService.getAllApplications());
        model.addAttribute("latestUpdate", announcementRepo.findTopByOrderByIdDesc());
        return "adminDashboard.html";
    }

    @PostMapping("/approve")
    public String approveApplication(
            @RequestParam("usn") String usn,
            @RequestParam("validFrom") String validFrom,
            @RequestParam("validTo") String validTo) {

        PassApplication passApp = passService.findByUsn(usn);
        if (passApp != null) {
            passApp.setStatus("Approved");
            passApp.setValidFrom(validFrom);
            passApp.setValidTo(validTo);
            passApp.setRejectionReason(null);
            passService.saveApplication(passApp);
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/reject")
    public String rejectApplication(
            @RequestParam("usn") String usn,
            @RequestParam("rejectionReason") String rejectionReason) {

        PassApplication passApp = passService.findByUsn(usn);
        if (passApp != null) {
            passApp.setStatus("Rejected");
            passApp.setRejectionReason(rejectionReason);
            passApp.setValidFrom(null);
            passApp.setValidTo(null);
            passService.saveApplication(passApp);
        }
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/delete/{usn}")
    public String deleteApplication(@PathVariable("usn") String usn) {
        passService.deleteByUsn(usn);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/update")
    public String addUpdate(@RequestParam("message") String message) {
        Announcement announcement = new Announcement();
        announcement.setMessage(message);
        announcementRepo.save(announcement);
        return "redirect:/admin/dashboard";
    }
    @GetMapping("/update/delete/{id}")
    public String deleteUpdate(@PathVariable("id") int id) {
        announcementRepo.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}