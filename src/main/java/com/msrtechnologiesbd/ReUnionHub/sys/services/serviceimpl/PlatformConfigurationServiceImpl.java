package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PlatformConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.PlatformConfiguration;
import com.msrtechnologiesbd.ReUnionHub.sys.model.PlatformChargeModel;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.PlatformConfigurationRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.PlatformConfigurationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PlatformChargeType;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class PlatformConfigurationServiceImpl implements PlatformConfigurationService {

    private final PlatformConfigurationRepo platformConfigurationRepo;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;

    @Override
    public BigDecimal calculatePlatformCharge(BigDecimal baseAmount) {

        PlatformConfiguration config = platformConfigurationRepo
                .findPlatformConfigurationByActive(true)
                .orElseThrow(() -> new RuntimeException("Platform configuration not found"));

        BigDecimal percentage = config.getPercentageCharge();

        if (percentage == null) {
            return BigDecimal.ZERO;
        }

        return baseAmount
                .multiply(percentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public PlatformConfigurationDto save(PlatformConfigurationDto obj, Long userId) {
        PlatformConfiguration savedEntity = platformConfigurationRepo.save(generateEntity(obj, userId, true));
        return generateDto(savedEntity);
    }

    @Override
    public PlatformConfigurationDto update(PlatformConfigurationDto obj, Long userId) {
        PlatformConfiguration savedEntity = platformConfigurationRepo.save(generateEntity(obj, userId, false));
        return generateDto(savedEntity);
    }

    @Override
    public boolean delete(PlatformConfigurationDto obj, Long userId) {
        return false;
    }

    @Override
    public PlatformConfigurationDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<PlatformConfigurationDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(),pageableBodyRequest.getSize());
        Page<PlatformConfiguration> itemPage = platformConfigurationRepo.findAll(pageRequest);
        List<PlatformConfigurationDto> objList = convertEntityListToDtoList(itemPage.stream());
        return new PageImpl<>(objList,pageRequest,itemPage.getTotalElements());
    }

    //==============================================================
    //              Convert Dto to Entity && Entity to Dto
    //==============================================================
    private PlatformConfiguration generateEntity(PlatformConfigurationDto dto, Long userId, Boolean isSaved) {
        PlatformConfiguration entity = new PlatformConfiguration();
        BeanUtils.copyProperties(dto, entity);
        if (isSaved) {
            entity.setEntryUser(userId);
            baseUtils.setEntryUserInfo(entity);
        } else {
            PlatformConfiguration dbEntity = platformConfigurationRepo.findById(dto.getId()).get();
            entity.setUpdateUser(userId);
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private PlatformConfigurationDto generateDto(PlatformConfiguration entity) {
        return modelMapper.map(entity, PlatformConfigurationDto.class);
    }


    private List<PlatformConfigurationDto> convertEntityListToDtoList(Stream<PlatformConfiguration> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }
}
