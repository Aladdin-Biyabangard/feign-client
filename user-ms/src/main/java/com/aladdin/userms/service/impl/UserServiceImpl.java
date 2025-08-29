package com.aladdin.userms.service.impl;

import com.aladdin.userms.dao.domain.UserEntity;
import com.aladdin.userms.dao.repository.UserRepository;
import com.aladdin.userms.exception.NotFoundException;
import com.aladdin.userms.mapper.UserMapper;
import com.aladdin.userms.model.dto.UserResponse;
import com.aladdin.userms.model.dto.CustomPage;
import com.aladdin.userms.model.dto.CustomPageRequest;
import com.aladdin.userms.model.dto.UserRequest;
import com.aladdin.userms.model.enums.Status;
import com.aladdin.userms.service.abstraction.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.aladdin.userms.mapper.PageMapper.PAGE_MAPPER;
import static com.aladdin.userms.model.enums.ErrorConstants.USER_NOT_FOUND;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public void save(UserRequest dto) {
        log.info("ActionLog.save().STARTED");
        var entity = userMapper.toEntity(dto);
        userRepository.save(entity);
        log.info("ActionLog.save().SUCCESS");
    }


    @Override
    @Transactional
    public void update(Long id, UserRequest dto) {
        log.info("ActionLog.update().STARTED");
        var user = fetchUser(id);
        userMapper.updateEntity(user, dto);
        log.info("ActionLog.update().SUCCESS");
    }

    @Override
    public CustomPage<UserResponse> findAll(CustomPageRequest pageRequest) {
        log.info("ActionLog.findAll().STARTED");
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var users = userRepository.findAll(pageable);
        var response = PAGE_MAPPER.toCustomPage(users, userMapper::toResponse);
        log.info("ActionLog.findAll().SUCCESS");
        return response;
    }

    @Override
    public UserResponse findById(Long id) {
        log.info("ActionLog.findById().STARTED");
        var user = fetchUser(id);
        var response = userMapper.toResponse(user);
        log.info("ActionLog.findById().SUCCESS");
        return response;
    }

    @Override
    public void delete(Long id) {
        log.info("ActionLog.delete().STARTED");
        var user = fetchUser(id);
        user.setStatus(Status.DELETED);
        userRepository.save(user);
        log.info("ActionLog.delete().SUCCESS");
    }

    @Override
    public UserEntity fetchUser(Long id) {
        log.info("ActionLog.fetchCourse().STARTED");
        var course = userRepository.findById(id).orElseThrow(() -> new NotFoundException(USER_NOT_FOUND.getMessage().formatted(id),
                USER_NOT_FOUND.getCode()));
        log.info("ActionLog.fetchCourse().SUCCESS");
        return course;
    }
}
