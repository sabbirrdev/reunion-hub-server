package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleDrawRequestDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleDrawResultDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleWinnerDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.RafflePrize;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.RaffleWinner;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.AppUserRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.RafflePrizeRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.RaffleWinnerRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.ReunionRegistrationRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RaffleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class RaffleServiceImpl implements RaffleService {

    private final ReunionRegistrationRepo registrationRepo;
    private final RafflePrizeRepo prizeRepo;
    private final RaffleWinnerRepo winnerRepo;
    private final BaseUtils baseUtils;

    @Override
    @Transactional
    public RaffleWinnerDto drawNextWinner(Long adminId) {

        // 1. Get next available prize
        RafflePrize prize = prizeRepo.findNextAvailablePrize().orElseThrow(() -> new RuntimeException("No prizes available"));

        // 2. Get already winning registrations
        List<Long> usedRegistrationIds = winnerRepo.findAllRegistrationIds();

        // 3. Get eligible students ONLY
        List<ReunionRegistration> candidates = registrationRepo.findEligibleStudentsExcluding(usedRegistrationIds);

        if (candidates.isEmpty()) {
            throw new RuntimeException("No eligible participants left");
        }

        // 4. Spin logic (random selection)
        Collections.shuffle(candidates);
        ReunionRegistration winner = candidates.get(0);

        // 5. Save result
        RaffleWinner entity = new RaffleWinner();
        entity.setPrize(prize);
        entity.setReunionRegistration(winner);
        entity.setSelectedAt(LocalDateTime.now());
        entity.setMethod("AUTO");
        baseUtils.setEntryUserInfo(entity);

        winnerRepo.save(entity);

        // 6. Build response
        RaffleWinnerDto dto = new RaffleWinnerDto();
        dto.setRegistrationId(winner.getId());
        dto.setFullName(winner.getFullName());
        dto.setEmail(winner.getEmail());
        dto.setPhone(winner.getPhone());
        dto.setPrizeTitle(prize.getTitle());
        dto.setPrizeRank(prize.getRank());
        dto.setMethod("AUTO");

        return dto;
    }
}