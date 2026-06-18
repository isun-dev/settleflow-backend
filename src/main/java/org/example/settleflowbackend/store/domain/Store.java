package org.example.settleflowbackend.store.domain;

import jakarta.persistence.*;
import org.example.settleflowbackend.common.domain.BaseTimeEntity;

@Entity // 이 클래스가 JPA Entity라는 뜻
@Table(name = "stores")
public class Store extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING) // enum 값을 DB에 어떤 방식으로 저장할지 결정하는 어노테이션
    @Column(name = "status", nullable = false, length = 20)
    private StoreStatus status;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StoreStatus getStatus() {
        return status;
    }

    protected Store() {

    }

    private Store(String name) {
        this.name = name;
        this.status = StoreStatus.ACTIVE;
    }

    public static Store create(String name) {
        validateName(name);
        return new Store(name);
    }

    /**
     * Entity 검증:
     * - 도메인 객체가 항상 올바른 상태를 유지하도록 보장
     *
     * @param name
     */
    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Store Name cannot be null or blank");
        }
    }
}
