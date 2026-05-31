package com.msrtechnologiesbd.ReUnionHub.sys.services;
import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RefreshTokenDto;

import java.util.Optional;

public interface RefreshTokenService extends BaseService<RefreshTokenDto> {

    boolean isRefreshTokenPresent(Long userId);
    Optional<RefreshTokenDto> findByToken(String token);
}
