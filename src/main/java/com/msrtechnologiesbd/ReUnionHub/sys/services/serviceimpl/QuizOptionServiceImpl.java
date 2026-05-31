package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizOptionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Quiz;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizOption;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizQuestion;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizOptionRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizQuestionRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.QuizRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizOptionService;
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
public class QuizOptionServiceImpl implements QuizOptionService {
    private final BaseUtils baseUtils;
    private final QuizOptionRepo quizOptionRepo;
    private final ModelMapper modelMapper;
    private final QuizRepo quizRepo;
    private final QuizQuestionRepo quizQuestionRepo;

    @Override
    public QuizOptionDto save(QuizOptionDto obj, Long userId) {
        QuizOption entity = generateEntity(obj,true);
        entity.setId(null);
        quizOptionRepo.save(entity);

        return generateDto(entity);
    }

    @Override
    public QuizOptionDto update(QuizOptionDto obj, Long userId) {
        QuizOption entity = generateEntity(obj,true);
        entity.setId(null);
        quizOptionRepo.save(entity);

        return generateDto(entity);
    }

    @Override
    public boolean delete(QuizOptionDto obj, Long userId) {
        return false;
    }

    @Override
    public QuizOptionDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<QuizOptionDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(),pageableBodyRequest.getSize());
        Page<QuizOption> menuItemPage = quizOptionRepo.findAll(pageRequest);
        List<QuizOptionDto> objList = convertEntityListToDtoList(menuItemPage.stream());
        return new PageImpl<>(objList,pageRequest,menuItemPage.getTotalElements());
    }


    private QuizOption generateEntity(QuizOptionDto dto, boolean isSaved) {
        QuizOption entity = new QuizOption();
        BeanUtils.copyProperties(dto,entity);
        QuizQuestion quizQuestion = quizQuestionRepo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("No Question available"));

        if (isSaved) {
            baseUtils.setEntryUserInfo(entity);
        } else {
            QuizOption dbEntity = quizOptionRepo.findById(dto.getId()).get();
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private List<QuizOptionDto> convertEntityListToDtoList(Stream<QuizOption> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    public QuizOptionDto generateDto(QuizOption entity) {
        return modelMapper.map(entity, QuizOptionDto.class);
    }
}
