package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RaffleService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@RestController
@AllArgsConstructor
@RequestMapping(SYSTEM_ADMIN_END_POINT)
public class RaffleDrawController {
    private final BaseUtils baseUtils;
    private final RaffleService raffleService;
    private final AuthTokenUtils authTokenUtils;

    @GetMapping("/get-winner")
    public BaseResponse drawNextWinner(HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(raffleService.drawNextWinner(authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
