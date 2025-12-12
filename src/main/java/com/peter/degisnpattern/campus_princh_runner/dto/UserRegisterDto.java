package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDto {
    private String phone;
    private String password;
    private String username;
    private String gender;
    private Integer age;
    private String college;
    private String userType;
    private String studentId;
    private String major;
    private String staffId;
    private String position;
}
