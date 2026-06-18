package org.example.settleflowbackend.store.service;


import org.example.settleflowbackend.store.domain.Store;
import org.example.settleflowbackend.store.dto.StoreCreateRequest;
import org.example.settleflowbackend.store.dto.StoreResponse;
import org.example.settleflowbackend.store.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Transactional
    public StoreResponse createStore(StoreCreateRequest storeCreateRequest) {
        Store savedStore = storeRepository.save(Store.create(storeCreateRequest.name()));
        return StoreResponse.from(savedStore);
    }

    @Transactional(readOnly = true)
    public StoreResponse getStore(Long storeId) {
        Store store = storeRepository.findById(storeId).orElseThrow(() -> new IllegalArgumentException("상점이 존재하지 않습니다. storeId=" + storeId));
        return StoreResponse.from(store);

    }
}
