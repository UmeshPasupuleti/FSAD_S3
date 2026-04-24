package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.entity.StudyPlan;
import java.util.List;
import com.student.entity.User;

public interface StudyPlanRepository extends JpaRepository<StudyPlan, Long> {
	List<StudyPlan> findByUser(User user);
}