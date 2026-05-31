package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.PlatformConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlatformConfigurationRepo extends JpaRepository<PlatformConfiguration, Long> {

    Optional<PlatformConfiguration> findByNameAndActiveTrue(String name);

    Optional<PlatformConfiguration> findPlatformConfigurationByActive(Boolean active);
}
