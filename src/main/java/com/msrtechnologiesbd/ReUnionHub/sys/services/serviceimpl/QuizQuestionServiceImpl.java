package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizOptionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizQuestionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Quiz;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizOption;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizQuestion;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizQuestionRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizQuestionService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class QuizQuestionServiceImpl implements QuizQuestionService {
    private final ModelMapper modelMapper;
    private final BaseUtils baseUtils;
    private final QuizQuestionRepo quizQuestionRepo;
    private final QuizRepo quizRepo;

    @Override
    public QuizQuestionDto save(QuizQuestionDto obj, Long userId) {
        QuizQuestion entity = generateEntity(obj,true);
        entity.setId(null);
        quizQuestionRepo.save(entity);
        return generateDto(entity);
    }

    @Override
    public QuizQuestionDto update(QuizQuestionDto obj, Long userId) {
        QuizQuestion entity = generateEntity(obj,true);
        quizQuestionRepo.save(entity);
        return generateDto(entity);
    }

    @Override
    public boolean delete(QuizQuestionDto obj, Long userId) {
        return false;
    }

    @Override
    public QuizQuestionDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<QuizQuestionDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {

        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(), pageableBodyRequest.getSize());

        Page<QuizQuestion> page = quizQuestionRepo.findAllWithOptions(pageRequest);
        List<QuizQuestionDto> dtoList = convertEntityListToDtoList(page.getContent().stream());

        return new PageImpl<>(
                dtoList,
                pageRequest,
                page.getTotalElements()
        );
    }

    private QuizQuestion generateEntity(QuizQuestionDto dto, boolean isSaved) {
        QuizQuestion entity = new QuizQuestion();
        BeanUtils.copyProperties(dto,entity);
        Quiz quiz = quizRepo.findById(dto.getQuizId()).orElseThrow(() -> new RuntimeException("No Quiz available"));
        entity.setQuiz(quiz);

        long correctCount = dto.getOptions().stream().filter(o -> Boolean.TRUE.equals(o.getIsCorrect())).count();

        if(correctCount != 1){
            throw new RuntimeException("Exactly one correct option required");
        }

        List<QuizOption> options = dto.getOptions().stream().map(o -> {
                    QuizOption option = new QuizOption();
                    option.setOptionText(o.getOptionText());
                    option.setIsCorrect(o.getIsCorrect());
                    option.setQuizQuestion(entity);
                    baseUtils.setEntryUserInfo(option);
                    return option;
                }).toList();

        entity.setOptions(options);



        if (isSaved) {
            baseUtils.setEntryUserInfo(entity);
        } else {
            QuizQuestion dbEntity = quizQuestionRepo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("No Quiz Question Found"));;
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private List<QuizQuestionDto> convertEntityListToDtoList(Stream<QuizQuestion> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    public QuizQuestionDto generateDto(QuizQuestion entity) {
        return modelMapper.map(entity, QuizQuestionDto.class);
    }
}
