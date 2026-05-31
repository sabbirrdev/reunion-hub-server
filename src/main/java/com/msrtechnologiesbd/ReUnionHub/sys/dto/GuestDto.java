package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.GuestType;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GuestDto extends BaseDto {

    private Long registrationId;
    private String name;
    private GuestType guestType; // SPOUSE, CHILD, PARENT
    private Integer age;
}
