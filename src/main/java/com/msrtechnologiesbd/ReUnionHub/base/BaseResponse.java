package com.msrtechnologiesbd.ReUnionHub.base;

import lombok.Builder;
import lombok.Data;

/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */
@Data
@Builder
public class BaseResponse {
    private int statusCode;
    private Boolean status;
    private String message;
    private String messageBn;
    private Object data;
}
