package com.msrtechnologiesbd.ReUnionHub.sys.repository;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Payment;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepo extends JpaRepository<Payment,Long> {

    Optional<Payment> findByTransactionId(String transactionId);

    Page<Payment> findByReunionRegistration_AppUser_Id(Long userId, Pageable pageable);

    boolean existsByReunionRegistration_IdAndStatus(Long registrationId, PaymentStatus status);
}
