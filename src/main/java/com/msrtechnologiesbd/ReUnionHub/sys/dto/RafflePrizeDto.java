package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import jakarta.persistence.Column;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RafflePrizeDto extends BaseDto {
    private String title;
    private Integer rank;
    private String description;
}
