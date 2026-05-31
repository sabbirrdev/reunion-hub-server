package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.RaffleWinner;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RaffleWinnerRepo extends JpaRepository<RaffleWinner,Long> {
    @Query("""
    SELECT w.reunionRegistration.id
    FROM RaffleWinner w
""")
    List<Long> findAllRegistrationIds();
}
