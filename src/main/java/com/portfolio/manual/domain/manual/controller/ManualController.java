package com.portfolio.manual.domain.manual.controller;

import com.portfolio.manual.domain.manual.entity.Manual;
import com.portfolio.manual.domain.manual.service.ManualService;
import com.portfolio.manual.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manuals")
@RequiredArgsConstructor
@Tag(name = "메뉴얼 조회", description = "사용자 권한에 따른 메뉴얼 조회 API")
public class ManualController {

    private final ManualService manualService;

    @Operation(
        summary = "메뉴얼 목록 조회",
        description = "로그인한 사용자의 권한에 해당하는 메뉴얼만 반환합니다. 권한이 없는 메뉴얼은 목록에 포함되지 않습니다."
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<Manual>>> getManuals(@RequestParam Long userId) {
        return ResponseEntity.ok(ApiResponse.ok(manualService.getAccessibleManuals(userId)));
    }

    @Operation(
        summary = "메뉴얼 단건 조회",
        description = "메뉴얼 ID로 단건 조회합니다. 해당 메뉴얼에 대한 권한이 없으면 403을 반환합니다."
    )
    @GetMapping("/{manualId}")
    public ResponseEntity<ApiResponse<Manual>> getManual(
            @PathVariable Long manualId,
            @RequestParam Long userId) {
        return ResponseEntity.ok(ApiResponse.ok(manualService.getManual(manualId, userId)));
    }
}
