package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;
import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.*;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.*;
import com.msrtechnologiesbd.ReUnionHub.sys.model.*;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.*;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class QuizServiceImpl implements QuizService {

    private final QuizRepo quizRepo;
    private final QuizQuestionRepo questionRepo;
    private final QuizOptionRepo optionRepo;
    private final QuizSubmissionRepo submissionRepo;
    private final ReunionRegistrationRepo reunionRegistrationRepo;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;

    @Override
    public QuizStartModel startQuiz(Long quizId,Long userId) {

        Quiz quiz = quizRepo.findById(quizId).orElseThrow(() -> new RuntimeException("Quiz not found"));

        List<QuizQuestion> questions = questionRepo.findQuestionsWithOptions(quizId);

        List<QuizQuestionViewModel> questionDtos = questions.stream()
                        .map(this::generatePublicQuizQuestionView)
                        .toList();


        QuizStartModel dto = new QuizStartModel();
        dto.setQuizId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        dto.setDescription(quiz.getDescription());
        dto.setQuestions(questionDtos);

        return dto;
    }



    @Override
    public QuizDto save(QuizDto obj, Long userId) {
        Quiz entity = generateEntity(obj,true);
        entity.setId(null);
        quizRepo.save(entity);

        return generateDto(entity);
    }


    @Override
    public QuizDto update(QuizDto obj, Long userId) {
        Quiz entity = generateEntity(obj,false);
        quizRepo.save(entity);
        return generateDto(entity);
    }

    @Override
    public boolean delete(QuizDto obj, Long userId) {
        if (!ObjectUtils.isEmpty(obj.getId())) {
            Quiz entity = new Quiz();
            entity.setId(obj.getId());
            quizRepo.delete(entity);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public QuizDto getById(Long id, Long userId) {
        Optional<Quiz> dataList = quizRepo.findById(id);
        return dataList.map(this::generateDto).orElse(null);
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<QuizDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(),pageableBodyRequest.getSize());
        Page<Quiz> menuItemPage = quizRepo.findAll(pageRequest);
        List<QuizDto> objList = convertEntityListToDtoList(menuItemPage.stream());
        return new PageImpl<>(objList,pageRequest,menuItemPage.getTotalElements());
    }


    private Quiz generateEntity(QuizDto dto, boolean isSaved) {
        Quiz entity = new Quiz();
        BeanUtils.copyProperties(dto,entity);
        if (isSaved) {
            baseUtils.setEntryUserInfo(entity);
        } else {
            Quiz dbEntity = quizRepo.findById(dto.getId()).get();
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private List<QuizDto> convertEntityListToDtoList(Stream<Quiz> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    public QuizDto generateDto(Quiz entity) {
        return modelMapper.map(entity, QuizDto.class);
    }

    private QuizQuestionViewModel generatePublicQuizQuestionView( QuizQuestion entity) {

        QuizQuestionViewModel dto = new QuizQuestionViewModel();

        dto.setId(entity.getId());

        dto.setQuestionText(entity.getQuestionText());

        List<QuizOptionViewModel> options =
                entity.getOptions()
                        .stream()
                        .map(o -> {
                            QuizOptionViewModel option = new QuizOptionViewModel();
                            option.setId(o.getId());
                            option.setOptionText(o.getOptionText());
                            return option;
                        }).toList();
        dto.setOptions(options);

        return dto;
    }
}