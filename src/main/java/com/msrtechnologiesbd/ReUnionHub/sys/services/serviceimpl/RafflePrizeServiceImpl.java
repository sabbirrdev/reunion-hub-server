package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RafflePrizeDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.RafflePrize;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.RafflePrizeRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RafflePrizeService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RafflePrizeServiceImpl implements RafflePrizeService {
    private final RafflePrizeRepo rafflePrizeRepo;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;

    @Override
    public RafflePrizeDto save(RafflePrizeDto obj, Long userId) {
        RafflePrize entity = generateEntity(obj);
        entity.setId(null);
        rafflePrizeRepo.save(entity);

        return generateDto(entity);
    }

    @Override
    public RafflePrizeDto update(RafflePrizeDto obj, Long userId) {

        RafflePrize entity = rafflePrizeRepo.findById(obj.getId()).orElseThrow(() -> new RuntimeException("Prize not found"));

        entity.setTitle(obj.getTitle());
        entity.setRank(obj.getRank());
        entity.setDescription(obj.getDescription());

        rafflePrizeRepo.save(entity);

        return generateDto(entity);
    }

    @Override
    public boolean delete(RafflePrizeDto obj, Long userId) {

        if (obj.getId() == null) {
            return false;
        }

        rafflePrizeRepo.deleteById(obj.getId());

        return true;
    }

    @Override
    public RafflePrizeDto getById(Long id, Long userId) {

        RafflePrize entity = rafflePrizeRepo.findById(id).orElseThrow(() -> new RuntimeException("Prize not found"));

        return generateDto(entity);
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        List<RafflePrize> list = rafflePrizeRepo.findAll();
        return  null;
    }

    @Override
    public Page<RafflePrizeDto> getPageableAllData(BasePageableRequest request, Long userId) {

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), Sort.by(Sort.Direction.ASC, "rank"));

        Page<RafflePrize> page = rafflePrizeRepo.findAll(pageable);

        List<RafflePrizeDto> dtoList = convertToDtoList(page.getContent());

        return new PageImpl<>(dtoList, pageable, page.getTotalElements());
    }

    private RafflePrize generateEntity(RafflePrizeDto dto) {
        RafflePrize entity = new RafflePrize();
        BeanUtils.copyProperties(dto,entity);
        baseUtils.setEntryUserInfo(entity);
        return entity;
    }

    private RafflePrizeDto generateDto(RafflePrize entity) {
        return modelMapper.map(entity, RafflePrizeDto.class);
    }

    private List<RafflePrizeDto> convertToDtoList(List<RafflePrize> list) {

        return list.stream().map(this::generateDto).toList();
    }
}
