package com.peter.degisnpattern.campus_princh_runner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Long id;
    private String nickname;
    private String avatar;
    private String phone;
    private String password;
    private String role;
    private String token;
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
