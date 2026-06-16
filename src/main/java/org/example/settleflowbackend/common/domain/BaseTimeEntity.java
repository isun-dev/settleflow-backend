package org.example.settleflowbackend.common.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@MappedSuperclass // 이 클래스의 필드를 자식 Entity 테이블 컬럼으로 물려주기 위해 사용
@EntityListeners(AuditingEntityListener.class) // createdAt, updatedAt 값을 자동으로 넣기 위해 사용
public abstract class BaseTimeEntity { // 이 클래스는 직접 객체로 만들 대상이 아니라 상속 전용임을 표현

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
