package com.jobportal.service;

import com.jobportal.entity.User;

public interface UserService {

	User registerUser(User user);

	User getUserById(Long id);
}
