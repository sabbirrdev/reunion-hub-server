package com.msrtechnologiesbd.ReUnionHub.sys.repository;

import com.msrtechnologiesbd.ReUnionHub.sys.entity.RafflePrize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RafflePrizeRepo extends JpaRepository<RafflePrize,Long> {

    @Query(value = """
    SELECT * FROM raffle_prizes p
    WHERE p.id NOT IN (
        SELECT prize_id FROM raffle_winners
    )
    ORDER BY rank ASC
    LIMIT 1
""", nativeQuery = true)
    Optional<RafflePrize> findNextAvailablePrize();
}
