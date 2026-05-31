package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizQuestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizQuestionRepo extends JpaRepository<QuizQuestion,Long> {
    @Query("""
        SELECT DISTINCT q
        FROM QuizQuestion q
        LEFT JOIN FETCH q.options
        WHERE q.quiz.id = :quizId
    """)
    List<QuizQuestion> findQuestionsWithOptions(
            @Param("quizId") Long quizId
    );

    @Query("""
    SELECT DISTINCT q
    FROM QuizQuestion q
    LEFT JOIN FETCH q.options
""")
    Page<QuizQuestion> findAllWithOptions(Pageable pageable);
}
