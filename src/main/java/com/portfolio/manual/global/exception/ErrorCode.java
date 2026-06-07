package com.portfolio.manual.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    USER_NOT_FOUND(404, "존재하지 않는 사용자입니다."),
    MANUAL_NOT_FOUND(404, "존재하지 않는 메뉴얼입니다."),
    ACCESS_DENIED(403, "접근 권한이 없는 메뉴얼입니다.");

    private final int status;
    private final String message;
}
