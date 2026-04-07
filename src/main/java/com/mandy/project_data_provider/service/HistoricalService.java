package com.mandy.project_data_provider.service;


import org.springframework.stereotype.Service;
import com.mandy.project_data_provider.cache.HistoricalDataCache;
import com.mandy.project_data_provider.client.YahooFinanceClient;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

/**
 * 歷史資料服務
 */
@Service
public class HistoricalService {

    private final YahooFinanceClient yahooClient;
    private final HistoricalDataCache cache;

    public HistoricalService(YahooFinanceClient yahooClient, HistoricalDataCache cache) {
        this.yahooClient = yahooClient;
        this.cache = cache;
    }

    /**
     * 獲取歷史股價
     * @param symbol 股票代號
     * @param days 要往回拿幾天
     * @return CSV 格式的歷史資料
     */
    public String getHistoricalData(String symbol, int days) {
        // 1. 先檢查快取
        if (cache.contains(symbol)) {
            return cache.get(symbol);
        }
        
        // 2. 計算時間範圍
        long endTime = Instant.now().getEpochSecond();  // 現在時間
        long startTime = LocalDate.now()
                .minusDays(days)
                .atStartOfDay(ZoneId.systemDefault())
                .toEpochSecond();  // days 天前的時間
        
        // 3. 從 Yahoo 下載
        String csvData = yahooClient.downloadHistoricalData(symbol, startTime, endTime);
        
        // 4. 存入快取
        cache.put(symbol, csvData);
        
        return csvData;
    }

    /**
     * 獲取並解析好的歷史資料
     */
    public List<String[]> getParsedHistoricalData(String symbol, int days) {
        String csvData = getHistoricalData(symbol, days);
        return yahooClient.parseCsv(csvData);
    }
}