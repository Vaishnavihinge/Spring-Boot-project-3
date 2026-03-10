package com.userapi.repository;

import com.userapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface UserRepository extends JpaRepository<User, Long> {
}
