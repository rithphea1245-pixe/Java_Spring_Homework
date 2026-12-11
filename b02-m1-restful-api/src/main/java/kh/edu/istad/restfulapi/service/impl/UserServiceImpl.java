package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.mapper.UserMapper;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import kh.edu.istad.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    // validate



    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse updateById (UUID id , UserUpdateRequest userUpdateRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                ));
        log.info("Before Mapping : {} " , user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest,user);
        log.info("After mapping : {} " , user);

        userRepository.save(user);
        return userMapper.mapUserToUserResponse(user);
    }

    @Override
    public void deleteById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                ));

        userRepository.delete(user);
        log.info("After deleting user : {}", id);
    }

//    @Override
//    public UserResponse create(UserCreateRequest userCreateRequest) {
//
//        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
//        user.setIsActive(true);
//        user.setFullName(userCreateRequest.fullName());
//        user.setUsername(userCreateRequest.username());
//        user.setPassword(userCreateRequest.password());
//        user.setIsActive(true);
//
//        User savedUser = userRepository.save(user);
//        log.info("After saving user : {}" , user.getId());
//
//        return userMapper.mapUserToUserResponse(savedUser);
//    }

@Override
public UserResponse create(UserCreateRequest userCreateRequest) {

    // Validate username
    if (userRepository.existsAllByUsername(userCreateRequest.username())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Username already exists"
        );
    }

    // Mapping
    User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);

    // Set default value
    user.setIsActive(true);

    // Save user
    User savedUser = userRepository.save(user);

    log.info("After saving user: {}", savedUser.getId());

    // Return response
    return userMapper.mapUserToUserResponse(savedUser);
}


    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .fullName(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                ));
    }




}
