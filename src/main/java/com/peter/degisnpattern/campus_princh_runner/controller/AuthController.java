package com.peter.degisnpattern.campus_princh_runner.controller;

import com.peter.degisnpattern.campus_princh_runner.dto.LoginByPasswordDto;
import com.peter.degisnpattern.campus_princh_runner.dto.OperationResult;
import com.peter.degisnpattern.campus_princh_runner.dto.UserRegisterDto;
import com.peter.degisnpattern.campus_princh_runner.dto.RequestResponse;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.service.AuthService;
import com.peter.degisnpattern.campus_princh_runner.utils.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public RequestResponse<User> loginByPassword(@RequestBody LoginByPasswordDto loginDto) {
        System.out.println("收到登录请求：\n用户电话：" + loginDto.getPhone() + "\n用户密码：" + loginDto.getPassword() + "\n\n");

        OperationResult<User> res = authService.loginByPassword(loginDto);
        if (!res.isSuccess()) {
            User user = res.getData();
            if (user == null) {
                System.out.println("登录失败，用户 " + loginDto.getPhone() + " 不存在，登录失败");
            } else {
                System.out.println("用户 " + res.getData().getNickname() +  " 登录失败：" + res.getMessage());
            }
            return RequestResponse.error("登录失败：" + res.getMessage());
        }

        res.getData().setPassword(null);
        res.getData().setToken(this.jwtUtil.generateToken(res.getData()));
        System.out.println("用户 " + res.getData().getNickname() + " 登录成功");
        return RequestResponse.success("登录成功", res.getData());
    }

    @PostMapping("/register")
    public RequestResponse<User> register(@RequestBody UserRegisterDto userRegisterDto) {
        System.out.println("收到注册请求：" + userRegisterDto.getUsername());
        var res = authService.userRegister(userRegisterDto);
        if (!res.isSuccess()) {
            return RequestResponse.error(res.getCode(), "注册失败：" + res.getMessage());
        }
        res.getData().setPassword(null);
        res.getData().setToken(this.jwtUtil.generateToken(res.getData()));
        return RequestResponse.success("注册成功", res.getData());
    }
}
