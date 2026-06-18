package org.example.settleflowbackend.store.dto;

import org.example.settleflowbackend.store.domain.Store;
import org.example.settleflowbackend.store.domain.StoreStatus;

import java.time.LocalDateTime;

/**
 * 사용하는 이유:
 * 1. Entity 내부 구조를 API에 노출하지 않기 위해
 * 2. API 응답 형식을 안정적으로 관리하기 위해
 * 3. 나중에 연관관계가 생겼을 때 Lazy Loading 문제를 피하기 위해
 * 4. 필요한 필드만 응답하기 위해
 *
 * @param id
 * @param name
 * @param status
 * @param createdAt
 * @param updatedAt
 */
public record StoreResponse(
        Long id,
        String name,
        StoreStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static StoreResponse from(Store store) {
        return new StoreResponse(store.getId(), store.getName(), store.getStatus(), store.getCreatedAt(), store.getUpdatedAt());
    }
}
