package com.mandy.project_data_provider.service;


import org.springframework.stereotype.Service;
import com.mandy.project_data_provider.client.FinnhubClient;
import com.mandy.project_data_provider.client.QuoteResponse;

/**
 * 報價服務
 * 提供股票報價的業務邏輯
 */
@Service
public class QuoteService {

    private final FinnhubClient finnhubClient;

    public QuoteService(FinnhubClient finnhubClient) {
        this.finnhubClient = finnhubClient;
    }

    /**
     * 獲取股票即時報價
     * @param symbol 股票代號
     * @return 報價資料
     */
    public QuoteResponse getQuote(String symbol) {
        // 直接呼叫 FinnhubClient，未來可在這裡加入快取邏輯
        return finnhubClient.getQuote(symbol);
    }
}