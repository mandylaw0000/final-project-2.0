package com.mandy.project_data_provider.cache;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 歷史資料快取（記憶體版）
 * 暫時記住歷史股價，避免重複下載
 */
@Component
public class HistoricalDataCache {

    // 使用 ConcurrentHashMap 儲存，執行緒安全
    // key: 股票代號, value: CSV 格式的歷史資料
    private final Map<String, String> cache = new ConcurrentHashMap<>();

    /**
     * 存入快取
     */
    public void put(String symbol, String data) {
        cache.put(symbol, data);
    }

    /**
     * 從快取讀取
     * @return 如果存在回傳資料，否則回傳 null
     */
    public String get(String symbol) {
        return cache.get(symbol);
    }

    /**
     * 檢查快取中是否有該股票資料
     */
    public boolean contains(String symbol) {
        return cache.containsKey(symbol);
    }

    /**
     * 清空所有快取
     */
    public void clear() {
        cache.clear();
    }
}