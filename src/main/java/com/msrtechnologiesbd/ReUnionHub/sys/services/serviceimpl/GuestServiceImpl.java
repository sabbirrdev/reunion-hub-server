package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.GuestDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.GuestService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GuestServiceImpl implements GuestService {
    @Override
    public GuestDto save(GuestDto obj, Long userId) {
        return null;
    }

    @Override
    public GuestDto update(GuestDto obj, Long userId) {
        return null;
    }

    @Override
    public boolean delete(GuestDto obj, Long userId) {
        return false;
    }

    @Override
    public GuestDto getById(Long id, Long userId) {
        return null;
    }

    @Override
    public List<BaseDropdownModel> getDropdownList(Long userId) {
        return List.of();
    }

    @Override
    public Page<GuestDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {
        return null;
    }
}
