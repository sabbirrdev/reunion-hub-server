package com.msrtechnologiesbd.ReUnionHub.sys.repository;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepo extends JpaRepository<RefreshToken, Integer> {

    Optional<RefreshToken> findByRefreshToken(String token);

    Optional<RefreshToken> findByAppUserId(Long Id);

}
