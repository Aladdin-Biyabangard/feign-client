package com.aladdin.userms.mapper;
import com.aladdin.userms.dao.domain.UserEntity;
import com.aladdin.userms.model.dto.UserResponse;
import com.aladdin.userms.model.dto.UserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toEntity(UserRequest dto);

    UserResponse toResponse(UserEntity entity);

    void updateEntity(@MappingTarget UserEntity entity, UserRequest dto);

}
