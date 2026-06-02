package com.portfolio.manual.domain.manual.repository;

import com.portfolio.manual.domain.manual.entity.Manual;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ManualRepository extends JpaRepository<Manual, Long> {

    // 사용자가 보유한 권한(menuCode)에 해당하는 메뉴얼만 조회
    @Query("SELECT m FROM Manual m WHERE m.menuCode IN " +
           "(SELECT up.menuCode FROM UserPermission up WHERE up.userId = :userId) " +
           "ORDER BY m.createdAt DESC")
    List<Manual> findAccessibleByUserId(@Param("userId") Long userId);
}
