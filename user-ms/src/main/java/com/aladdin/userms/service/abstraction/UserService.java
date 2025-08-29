package com.aladdin.userms.service.abstraction;

import com.aladdin.userms.dao.domain.UserEntity;
import com.aladdin.userms.model.dto.UserResponse;
import com.aladdin.userms.model.dto.CustomPage;
import com.aladdin.userms.model.dto.CustomPageRequest;
import com.aladdin.userms.model.dto.UserRequest;

public interface UserService {

    void save(UserRequest dto);

    void update(Long id, UserRequest dto);

    CustomPage<UserResponse> findAll(CustomPageRequest pageRequest);

    UserResponse findById(Long id);

    void delete(Long id);

    UserEntity fetchUser(Long id);

}
