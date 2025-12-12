package com.peter.degisnpattern.campus_princh_runner.service;

import com.peter.degisnpattern.campus_princh_runner.dto.OperationResult;
import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserMapper userMapper;

    UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public OperationResult<User> getUserProfileById(Long id) {
        User user = userMapper.findUserById(id);
        if (user == null) {
            return new OperationResult<>(400, false, "指定用户不存在", null);
        }
        return new OperationResult<>(200, true, "操作成功", user);
    }
}
