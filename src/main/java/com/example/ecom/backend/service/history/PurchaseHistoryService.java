package com.example.ecom.backend.service.history;

import com.example.ecom.backend.dto.history.response.PurchaseHistoryResponse;

import java.util.List;

public interface PurchaseHistoryService {
    List<PurchaseHistoryResponse> getMyHistory(Long userId);
    void delete(Long userId, Long historyId);
    void deleteAll(Long userId);
}
