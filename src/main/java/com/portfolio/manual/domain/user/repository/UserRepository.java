package com.portfolio.manual.domain.user.repository;

import com.portfolio.manual.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
