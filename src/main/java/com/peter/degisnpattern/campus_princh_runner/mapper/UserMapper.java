package com.peter.degisnpattern.campus_princh_runner.mapper;

import com.peter.degisnpattern.campus_princh_runner.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    User findUserByPhone(String phone);
    User findUserById(Long id);
    User findUserByUsername(String name);
    void createUser(User user);
}
