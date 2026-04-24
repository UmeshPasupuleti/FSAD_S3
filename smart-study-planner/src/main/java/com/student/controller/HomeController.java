package com.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.student.entity.User;
import com.student.entity.StudyPlan;
import com.student.services.StudyPlanService;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private StudyPlanService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/generate")
    public String generatePlan(@RequestParam String subject,
                               @RequestParam String difficulty,
                               Model model,
                               HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        StudyPlan plan = service.createPlan(subject, difficulty, user);

        model.addAttribute("subject", plan.getSubject());
        model.addAttribute("difficulty", plan.getDifficulty());
        model.addAttribute("hours", plan.getHours());

        return "result";
    }

    @GetMapping("/plans")
    public String viewPlans(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("plans", service.getUserPlans(user));

        return "plans";
    }

    @GetMapping("/delete/{id}")
    public String deletePlan(@PathVariable Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        service.deletePlan(id);

        return "redirect:/plans";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");

        List<StudyPlan> plans = service.getUserPlans(user);

        long total = plans.size();
        long hardCount = plans.stream()
                .filter(p -> p.getDifficulty().equalsIgnoreCase("Hard"))
                .count();

        long subjectCount = plans.stream()
                .map(StudyPlan::getSubject)
                .distinct()
                .count();

        model.addAttribute("total", total);
        model.addAttribute("subjectCount", subjectCount);
        model.addAttribute("hardCount", hardCount);
        model.addAttribute("plans", plans);

        return "dashboard";
    }
}