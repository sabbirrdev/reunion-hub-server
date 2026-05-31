package com.msrtechnologiesbd.ReUnionHub.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BaseDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private Boolean active = true;
    private LocalDateTime entryDate;

}
