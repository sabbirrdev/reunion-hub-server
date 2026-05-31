package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleDrawRequestDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleDrawResultDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RaffleWinnerDto;

public interface RaffleService {

    RaffleWinnerDto drawNextWinner(Long adminId);
}
