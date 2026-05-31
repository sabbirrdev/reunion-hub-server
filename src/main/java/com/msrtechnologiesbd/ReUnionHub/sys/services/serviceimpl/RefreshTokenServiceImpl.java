package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RefreshTokenDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.RefreshToken;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.RefreshTokenRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RefreshTokenService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final BaseUtils baseUtils;
    private RefreshTokenRepo refreshTokenRepo;
    private ModelMapper modelMapper;


    @Override
    public RefreshTokenDto save(RefreshTokenDto obj, Long userId) {
        RefreshToken savedEntity = refreshTokenRepo.save(generateEntity(obj, userId, true));
        return generateDto(savedEntity);
    }

    @Override
    public RefreshTokenDto update(RefreshTokenDto obj, Long userId) {
        RefreshToken savedEntity = refreshTokenRepo.save(generateEntity(obj, userId, false));
        return generateDto(savedEntity);
    }

    @Override
    public boolean delete(RefreshTokenDto obj, Long userId) {
        return false;
    }

    @Override
    public RefreshTokenDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return null;
    }


    @Override
    public Page<RefreshTokenDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        return null;
    }

    @Override
    public boolean isRefreshTokenPresent(Long userId) {
        return refreshTokenRepo.findByAppUserId(userId).isPresent();
    }

    @Override
    public Optional<RefreshTokenDto> findByToken(String token) {
        return refreshTokenRepo.findByRefreshToken(token).map(this::generateDto);
    }

    private RefreshToken generateEntity(RefreshTokenDto dto, Long userId, Boolean isSaved) {
        RefreshToken entity = new RefreshToken();
        if (isSaved) {
            BeanUtils.copyProperties(dto, entity);
            baseUtils.setEntryUserInfo(entity);
            entity.setEntryUser(userId);
        } else {
            RefreshToken dbEntity = refreshTokenRepo.findByAppUserId(dto.getAppUserId()).get();
            System.out.println("database entity" + dbEntity);
            BeanUtils.copyProperties(dbEntity, entity);
            entity.setExpireTime(Instant.now().plusMillis(60 * 60 * 1000));
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }
        return entity;
    }

    private List<RefreshTokenDto> convertEntityListToDtoList(Stream<RefreshToken> entityList) {
        return entityList.map(entity -> {
            return generateDto(entity);
        }).collect(Collectors.toList());
    }


    public RefreshTokenDto generateDto(RefreshToken entity) {
        return modelMapper.map(entity, RefreshTokenDto.class);
    }


}
