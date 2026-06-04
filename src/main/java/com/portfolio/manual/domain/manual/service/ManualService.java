package com.portfolio.manual.domain.manual.service;

import com.portfolio.manual.domain.manual.entity.Manual;
import com.portfolio.manual.domain.manual.repository.ManualRepository;
import com.portfolio.manual.domain.user.repository.UserPermissionRepository;
import com.portfolio.manual.domain.user.repository.UserRepository;
import com.portfolio.manual.global.exception.BusinessException;
import com.portfolio.manual.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ManualService {

    private final ManualRepository manualRepository;
    private final UserRepository userRepository;
    private final UserPermissionRepository userPermissionRepository;

    public List<Manual> getAccessibleManuals(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        return manualRepository.findAccessibleByUserId(userId);
    }

    public Manual getManual(Long manualId, Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Manual manual = manualRepository.findById(manualId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MANUAL_NOT_FOUND));

        if (!userPermissionRepository.existsByUserIdAndMenuCode(userId, manual.getMenuCode())) {
            throw new BusinessException(ErrorCode.ACCESS_DENIED);
        }

        return manual;
    }
}
