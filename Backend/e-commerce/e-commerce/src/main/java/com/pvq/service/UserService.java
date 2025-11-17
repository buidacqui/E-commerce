package com.pvq.service;

import com.pvq.model.User;
import com.pvq.exception.UserException;

public interface UserService {

    public User findUserById(Long userId) throws UserException;

    public User findUserProfileByJwt(String jwt) throws UserException;
}
