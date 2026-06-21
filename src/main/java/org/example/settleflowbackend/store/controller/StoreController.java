package org.example.settleflowbackend.store.controller;

import jakarta.validation.Valid;
import org.example.settleflowbackend.store.dto.StoreCreateRequest;
import org.example.settleflowbackend.store.dto.StoreResponse;
import org.example.settleflowbackend.store.service.StoreService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stores")
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    /**
     * @param storeCreateRequest
     * @return
     * @RequestBody: HTTP 요청 body에 있는 JSON을 Java 객체로 변환해라.
     * @Valid: Request DTO에 붙은 Bean Validation 어노테이션을 검사해라.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 생성 API에서는 보통 201 created 가 적합
    public StoreResponse createStore(@RequestBody @Valid StoreCreateRequest storeCreateRequest) {
        return storeService.createStore(storeCreateRequest);
    }

    @GetMapping("/{storeId}")
    public StoreResponse getStore(@PathVariable Long storeId) {
        return storeService.getStore(storeId);
    }
}
