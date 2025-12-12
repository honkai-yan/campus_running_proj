package com.peter.degisnpattern.campus_princh_runner.service;

import com.peter.degisnpattern.campus_princh_runner.dto.LoginByPasswordDto;
import com.peter.degisnpattern.campus_princh_runner.dto.OperationResult;
import com.peter.degisnpattern.campus_princh_runner.dto.UserRegisterDto;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class AuthService {
    private final UserMapper userMapper;

    AuthService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public OperationResult<User> loginByPassword(LoginByPasswordDto loginDto) {
        User user;

        try {
            user = userMapper.findUserByPhone(loginDto.getPhone());
        } catch (Exception e) {
            System.out.println("服务器内部错误：" + e.getMessage());
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }

        if (user == null) {
            return new OperationResult<>(400, false, "用户不存在", null);
        }

        if (Objects.equals(user.getPassword(), loginDto.getPassword())) {
            return new OperationResult<>(200, true, "操作成功", user);
        } else {
            return new OperationResult<>(400, false, "电话或密码不正确", user);
        }
    }

    @Transactional
    public OperationResult<User> userRegister(UserRegisterDto userRegisterDto) {
        // 用户是否已存在
        User u;

        try {
            u = userMapper.findUserByUsername(userRegisterDto.getUsername());
        } catch (Exception e) {
            System.out.println("userRegister错误：");
            e.printStackTrace();
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }

        if (u != null) {
            return new OperationResult<>(400, false, "用户已存在", null);
        }

        User user = User.builder()
                .username(userRegisterDto.getUsername())
                .avatar(null)
                .phone(userRegisterDto.getPhone())
                .password(userRegisterDto.getPassword())
                .role("requester")
                .token(null)
                .nickname(userRegisterDto.getUsername())
                .gender(userRegisterDto.getGender())
                .age(userRegisterDto.getAge())
                .college(userRegisterDto.getCollege())
                .userType(userRegisterDto.getUserType())
                .studentId(userRegisterDto.getStudentId())
                .major(userRegisterDto.getMajor())
                .staffId(userRegisterDto.getStaffId())
                .position(userRegisterDto.getPosition())
                .build();

        try {
            userMapper.createUser(user);
            User newUser = userMapper.findUserById(user.getId());
            if (newUser == null) {
                return new OperationResult<>(500, false, "添加用户失败", null);
            }

            return new OperationResult<>(200, true, "添加用户成功", newUser);
        } catch (Exception e) {
            System.out.println("用户" + userRegisterDto.getUsername() + "注册失败：");
            e.printStackTrace();
            return new OperationResult<>(500, false, "服务器内部错误", null);
        }
    }
}
