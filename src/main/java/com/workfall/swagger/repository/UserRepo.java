package com.workfall.swagger.repository;

import com.workfall.swagger.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
