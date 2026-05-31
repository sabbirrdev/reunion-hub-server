package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReunionRegistrationRepo extends JpaRepository<ReunionRegistration,Long> {

    @Query("""
    SELECT r
    FROM ReunionRegistration r
    WHERE r.active = true
    AND r.participantType = 'STUDENT'
    AND r.id NOT IN :excludedIds
""")
    List<ReunionRegistration> findEligibleStudentsExcluding(List<Long> excludedIds);

    Optional<ReunionRegistration> findByAppUser_Id(Long userId);

    Page<ReunionRegistration> findByAppUserId(Long appUserId, Pageable pageable);

}

///TODO: is approved implement when production ready
/// AND r.isApproved = true