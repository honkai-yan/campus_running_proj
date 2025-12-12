package com.peter.degisnpattern.campus_princh_runner.controller;

import com.peter.degisnpattern.campus_princh_runner.dto.OperationResult;
import com.peter.degisnpattern.campus_princh_runner.dto.RequestResponse;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.service.UserService;
import com.peter.degisnpattern.campus_princh_runner.utils.JwtUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/profile")
    public RequestResponse<User> getProfile(@RequestHeader("Authorization") String authHeader) {
        String[] authHeaderPair = authHeader.split(" ");
        if (!"Bearer".equals(authHeaderPair[0])) {
            System.out.println("访问令牌无效");
            return RequestResponse.error(401, "访问令牌无效");
        }

        String token = authHeaderPair[1];
        User user = this.jwtUtil.parseToken(token, "data", User.class);
        if (user == null) {
            System.out.println("访问令牌无效");
            return RequestResponse.error(401, "访问令牌无效");
        }

        OperationResult<User> res = userService.getUserProfileById(user.getId());
        if (!res.isSuccess()) {
            return RequestResponse.error(400, res.getMessage());
        }
        return RequestResponse.success("操作成功", res.getData());
    }
}
