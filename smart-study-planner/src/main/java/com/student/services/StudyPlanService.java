package com.student.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.StudyPlan;
import com.student.entity.User;
import com.student.repository.StudyPlanRepository;

@Service
public class StudyPlanService {

    @Autowired
    private StudyPlanRepository studyPlanRepository;

    public StudyPlan createPlan(String subject, String difficulty, User user) {

        int hours;

        if (difficulty.equalsIgnoreCase("Hard")) {
            hours = 4;
        } else if (difficulty.equalsIgnoreCase("Medium")) {
            hours = 2;
        } else {
            hours = 1;
        }

        StudyPlan plan = new StudyPlan();
        plan.setSubject(subject);
        plan.setDifficulty(difficulty);
        plan.setHours(hours);
        plan.setCompleted(false);
        plan.setUser(user);

        return studyPlanRepository.save(plan); // ✅ FIXED
    }

    public List<StudyPlan> getAllPlans() {
        return studyPlanRepository.findAll();
    }

    public void markAsCompleted(Long id) {
        StudyPlan plan = studyPlanRepository.findById(id).orElse(null);

        if (plan != null) {
            plan.setCompleted(true);
            studyPlanRepository.save(plan);
        }
    }

    public void deletePlan(Long id) {
        studyPlanRepository.deleteById(id);
    }
    public long getTotalPlans() {
        return studyPlanRepository.count();
    }

    public long getCompletedPlans() {
        return studyPlanRepository.findAll()
                .stream()
                .filter(plan -> plan.isCompleted())
                .count();
    }

    public long getPendingPlans() {
        return studyPlanRepository.findAll()
                .stream()
                .filter(plan -> !plan.isCompleted())
                .count();
    }

    public List<StudyPlan> getUserPlans(User user) {
        return studyPlanRepository.findByUser(user);
    }
}