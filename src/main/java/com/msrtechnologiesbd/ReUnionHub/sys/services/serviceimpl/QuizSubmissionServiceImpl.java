package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.AnswerDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizSubmissionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Quiz;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizOption;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizSubmission;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizResultModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizSubmitRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizOptionRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizSubmissionRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.ReunionRegistrationRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizSubmissionService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class QuizSubmissionServiceImpl implements QuizSubmissionService {
    private final BaseUtils baseUtils;
    private final QuizSubmissionRepo submissionRepo;
    private final ModelMapper modelMapper;
    private final QuizRepo quizRepo;
    private final ReunionRegistrationRepo reunionRegistrationRepo;
    private final QuizOptionRepo quizOptionRepo;

    @Override
    @Transactional
    public QuizResultModel submitQuiz(QuizSubmitRequestModel request,Long userId) {
        Quiz quiz = quizRepo.findById(request.getQuizId()).orElseThrow(() -> new RuntimeException("Quiz not found"));

        ReunionRegistration registration = reunionRegistrationRepo.findByAppUser_Id(userId).orElseThrow(() -> new RuntimeException("Registration not found"));

        // prevent multiple submission
        boolean alreadySubmitted = submissionRepo.existsByQuiz_IdAndReunionRegistration_Id(request.getQuizId(), registration.getId());

        if (alreadySubmitted) {
            throw new RuntimeException("Already submitted quiz");
        }

        QuizSubmission submission = new QuizSubmission();

        submission.setQuiz(quiz);
        submission.setReunionRegistration(registration);
        submission.setSubmittedAt(LocalDateTime.now());
        baseUtils.setEntryUserInfo(submission);

        int correct = 0;

        for (AnswerDto ans : request.getAnswers()) {

            QuizOption option = quizOptionRepo.findById(ans.getOptionId())
                            .orElseThrow(() -> new RuntimeException("Option not found"));

            if (Boolean.TRUE.equals(option.getIsCorrect())) {
                correct++;
            }
        }

        int total = request.getAnswers().size();

        int score = (total == 0) ? 0 : (correct * 100 / total);

        submission.setScore(score);
        submission.setTotalCorrect(correct);
        submission.setTotalQuestions(total);

        submissionRepo.save(submission);

        QuizResultModel result = new QuizResultModel();
        result.setSubmissionId(submission.getId());
        result.setTotalQuestions(total);
        result.setCorrectAnswers(correct);
        result.setScore(score);

        return result;
    }


    @Override
    public QuizSubmissionDto save(QuizSubmissionDto obj, Long userId) {
        QuizSubmission entity = generateEntity(obj,true);
        entity.setId(null);
        submissionRepo.save(entity);
        return generateDto(entity);
    }

    @Override
    public QuizSubmissionDto update(QuizSubmissionDto obj, Long userId) {
        QuizSubmission entity = generateEntity(obj,true);
        submissionRepo.save(entity);
        return generateDto(entity);
    }

    @Override
    public boolean delete(QuizSubmissionDto obj, Long userId) {
        return false;
    }

    @Override
    public QuizSubmissionDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<QuizSubmissionDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(),pageableBodyRequest.getSize());
        Page<QuizSubmission> menuItemPage = submissionRepo.findAll(pageRequest);
        List<QuizSubmissionDto> objList = convertEntityListToDtoList(menuItemPage.stream());
        return new PageImpl<>(objList,pageRequest,menuItemPage.getTotalElements());
    }

    private QuizSubmission generateEntity(QuizSubmissionDto dto, boolean isSaved) {
        QuizSubmission entity = new QuizSubmission();
        BeanUtils.copyProperties(dto,entity);
        if (isSaved) {
            baseUtils.setEntryUserInfo(entity);
        } else {
            QuizSubmission dbEntity = submissionRepo.findById(dto.getId()).get();
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private List<QuizSubmissionDto> convertEntityListToDtoList(Stream<QuizSubmission> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    public QuizSubmissionDto generateDto(QuizSubmission entity) {
        return modelMapper.map(entity, QuizSubmissionDto.class);
    }
}
