package com.msrtechnologiesbd.ReUnionHub.base;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */

@Data
public class BasePageableRequest {
    private Integer page;
    private Integer size;
    private String searchValue;
    
    private Long intParam1;
    private Long intParam2;
    private Long intParam3;
    private Long intParam4;
    private Long intParam5;
    private Long intParam6;
    private String stringParam1;
    private String stringParam2;
    private String stringParam3;
    private LocalDateTime dateParam1;
    private LocalDateTime dateParam2;

    private List<Integer> listIntParam1;
}
