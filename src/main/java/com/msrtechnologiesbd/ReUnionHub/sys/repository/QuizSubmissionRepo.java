package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizSubmissionRepo extends JpaRepository<QuizSubmission,Long> {
    boolean existsByQuiz_IdAndReunionRegistration_Id(Long quizId, Long registrationId);
}
