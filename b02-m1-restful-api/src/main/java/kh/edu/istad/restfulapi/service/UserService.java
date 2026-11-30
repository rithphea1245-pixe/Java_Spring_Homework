package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.model.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse create(UserCreateRequest userCreateRequest);

    void deleteById(UUID id);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

}
