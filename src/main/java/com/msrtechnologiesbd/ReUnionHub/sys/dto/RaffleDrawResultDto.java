package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class RaffleDrawResultDto extends BaseEntity {

    private Long campaignId;
    private int totalParticipants;
    private int winnerCount;

    private List<RaffleWinnerDto> winners;
}
