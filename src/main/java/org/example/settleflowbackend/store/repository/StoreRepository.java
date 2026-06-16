package org.example.settleflowbackend.store.repository;

import org.example.settleflowbackend.store.domain.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Store
 * → 이 Repository가 관리할 Entity 타입
 * <p>
 * Long
 * → Store의 ID 타입
 */
public interface StoreRepository extends JpaRepository<Store, Long> {
}
