package com.portfolio.manual.domain.user.controller;

import com.portfolio.manual.domain.user.entity.User;
import com.portfolio.manual.domain.user.entity.UserPermission;
import com.portfolio.manual.domain.user.repository.UserPermissionRepository;
import com.portfolio.manual.domain.user.repository.UserRepository;
import com.portfolio.manual.global.exception.BusinessException;
import com.portfolio.manual.global.exception.ErrorCode;
import com.portfolio.manual.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "사용자", description = "사용자 및 권한 조회 API")
public class UserController {

    private final UserRepository userRepository;
    private final UserPermissionRepository userPermissionRepository;

    @Operation(summary = "전체 사용자 목록 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> getUsers() {
        return ResponseEntity.ok(ApiResponse.ok(userRepository.findAll()));
    }

    @Operation(summary = "사용자 권한 조회", description = "특정 사용자가 보유한 메뉴 접근 권한 목록을 반환합니다.")
    @GetMapping("/{userId}/permissions")
    public ResponseEntity<ApiResponse<List<UserPermission>>> getPermissions(@PathVariable Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        return ResponseEntity.ok(ApiResponse.ok(userPermissionRepository.findByUserId(userId)));
    }
}
