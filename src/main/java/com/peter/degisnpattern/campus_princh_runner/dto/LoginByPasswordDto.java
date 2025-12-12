package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginByPasswordDto {
    private String phone;
    private String password;
}
