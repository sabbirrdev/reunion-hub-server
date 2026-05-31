package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;
import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.FeeConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PlatformConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.FeeConfiguration;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.PlatformConfiguration;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.FeeConfigurationRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.FeeConfigurationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class FeeConfigurationServiceImpl implements FeeConfigurationService {

    private final FeeConfigurationRepo feeConfigurationRepo;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;

    @Override
    public FeeConfigurationDto save(FeeConfigurationDto obj, Long userId) {
        FeeConfiguration savedEntity = feeConfigurationRepo.save(generateEntity(obj, userId, true));
        return generateDto(savedEntity);
    }

    @Override
    public FeeConfigurationDto update(FeeConfigurationDto obj, Long userId) {
        FeeConfiguration savedEntity = feeConfigurationRepo.save(generateEntity(obj, userId, false));
        return generateDto(savedEntity);
    }

    @Override
    public boolean delete(FeeConfigurationDto obj, Long userId) {
        return false;
    }

    @Override
    public FeeConfigurationDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<FeeConfigurationDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        PageRequest pageRequest = baseUtils.getPageRequest(pageableBodyRequest.getPage(),pageableBodyRequest.getSize());
        Page<FeeConfiguration> itemPage = feeConfigurationRepo.findAll(pageRequest);
        List<FeeConfigurationDto> objList = convertEntityListToDtoList(itemPage.stream());
        return new PageImpl<>(objList,pageRequest,itemPage.getTotalElements());
    }

    //==============================================================
    //              Convert Dto to Entity && Entity to Dto
    //==============================================================
    private FeeConfiguration generateEntity(FeeConfigurationDto dto, Long userId, Boolean isSaved) {
        FeeConfiguration entity = new FeeConfiguration();
        BeanUtils.copyProperties(dto, entity);
        if (isSaved) {
            entity.setEntryUser(userId);
            entity.setId(null);
            baseUtils.setEntryUserInfo(entity);
        } else {
            FeeConfiguration dbEntity = feeConfigurationRepo.findById(dto.getId()).get();
            entity.setUpdateUser(userId);
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private FeeConfigurationDto generateDto(FeeConfiguration entity) {
        return modelMapper.map(entity, FeeConfigurationDto.class);
    }


    private List<FeeConfigurationDto> convertEntityListToDtoList(Stream<FeeConfiguration> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    @Override
    public FeeConfigurationDto getByType(FeeType type) {
        return null;
    }

    @Override
    public List<FeeConfigurationDto> getAllActive() {
        return List.of();
    }

    @Override
    public BigDecimal calculateFee(FeeType type, int quantity) {
        FeeConfiguration config = feeConfigurationRepo.findFeeConfigurationByFeeTypeAndActive(type,true)
                .orElseThrow(() -> new RuntimeException("Fee config not found"));

        return config.getBaseAmount().multiply(BigDecimal.valueOf(quantity));
    }

}
