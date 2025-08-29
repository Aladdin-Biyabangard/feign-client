package com.aladdin.userms.dao.repository;

import com.aladdin.userms.dao.domain.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
