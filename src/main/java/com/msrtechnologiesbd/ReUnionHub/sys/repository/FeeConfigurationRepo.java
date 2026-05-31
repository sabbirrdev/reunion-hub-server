package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.FeeConfiguration;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FeeConfigurationRepo extends JpaRepository<FeeConfiguration, Long> {

    Optional<FeeConfiguration> findFeeConfigurationByFeeTypeAndActive(FeeType feeType, Boolean active);
}
