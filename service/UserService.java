package com.smartcrime.portal.service;

import com.smartcrime.portal.dto.UserDto;
import com.smartcrime.portal.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(String id);
    User getUserByBadgeNumber(String badgeNumber);
    User createUser(UserDto userDto);
    User updateUser(String id, UserDto userDto);
    void deleteUser(String id);
}
