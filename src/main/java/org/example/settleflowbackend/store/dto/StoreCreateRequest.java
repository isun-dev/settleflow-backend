package org.example.settleflowbackend.store.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO 검증:
 * - API 요청 형식이 올바른지 빠르게 검증
 * - 클라이언트 입력값 검증
 *
 * @param name
 * @NotBlank null
 * ""
 * "   " 요청이 오면 실패
 */
public record StoreCreateRequest(
        @NotBlank(message = "매장명은 필수입니다.")
        String name
) {
}

