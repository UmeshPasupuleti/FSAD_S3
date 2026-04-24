package com.student.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.User;
import com.student.entity.StudyPlan;
import com.student.repository.UserRepository;
import com.student.repository.StudyPlanRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudyPlanRepository studyPlanRepository;

    public void registerUser(User user) {
        userRepository.save(user);
    }

    public User loginUser(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    public List<StudyPlan> getUserPlans(User user) {
        return studyPlanRepository.findByUser(user); // ✅ CORRECT
    }
}