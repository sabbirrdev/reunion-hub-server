package com.msrtechnologiesbd.ReUnionHub.sys.repository;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address,Long> {
}
