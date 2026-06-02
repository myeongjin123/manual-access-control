package com.portfolio.manual.domain.user.repository;

import com.portfolio.manual.domain.user.entity.UserPermission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserPermissionRepository extends JpaRepository<UserPermission, Long> {

    List<UserPermission> findByUserId(Long userId);

    boolean existsByUserIdAndMenuCode(Long userId, String menuCode);
}
