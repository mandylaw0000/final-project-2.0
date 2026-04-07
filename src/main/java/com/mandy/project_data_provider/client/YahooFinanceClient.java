package com.mandy.project_data_provider.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Yahoo Finance 客戶端
 * 用於下載歷史股價 CSV 資料
 */
@Component
public class YahooFinanceClient {

    private final RestTemplate restTemplate;
    
    // Yahoo Finance 歷史資料下載網址
    private static final String YAHOO_URL = "https://query1.finance.yahoo.com/v7/finance/download";

    public YahooFinanceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * 下載歷史股價 CSV
     * @param symbol 股票代號
     * @param period1 開始時間戳（秒）
     * @param period2 結束時間戳（秒）
     * @return CSV 格式的字串
     */
    public String downloadHistoricalData(String symbol, long period1, long period2) {
        String url = String.format("%s/%s?period1=%d&period2=%d&interval=1d&events=history",
                YAHOO_URL, symbol, period1, period2);
        
        return restTemplate.getForObject(url, String.class);
    }

    /**
     * 解析 CSV 字串為 List<String[]>
     * CSV 格式：Date,Open,High,Low,Close,Adj Close,Volume
     */
    public List<String[]> parseCsv(String csvData) {
        List<String[]> rows = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new StringReader(csvData))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 跳過空行
                if (line.trim().isEmpty()) {
                    continue;
                }
                // 用逗號分割每一列
                String[] columns = line.split(",");
                rows.add(columns);
            }
        } catch (Exception e) {
            throw new RuntimeException("解析 CSV 失敗", e);
        }
        
        return rows;
    }
}