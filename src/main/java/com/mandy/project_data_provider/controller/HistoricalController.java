package com.mandy.project_data_provider.controller;

import org.springframework.web.bind.annotation.*;
import com.mandy.project_data_provider.service.HistoricalService;
import java.util.List;

@RestController
@RequestMapping("/provider")
public class HistoricalController {

    private final HistoricalService historicalService;

    public HistoricalController(HistoricalService historicalService) {
        this.historicalService = historicalService;
    }

    /**
     * GET /provider/historical?symbol=AAPL&days=30
     * 獲取歷史股價（回傳原始 CSV）
     */
    @GetMapping("/historical")
    public String getHistorical(@RequestParam String symbol, @RequestParam int days) {
        return historicalService.getHistoricalData(symbol, days);
    }

    /**
     * GET /provider/historical/parsed?symbol=AAPL&days=30
     * 獲取解析後的歷史股價
     */
    @GetMapping("/historical/parsed")
    public List<String[]> getParsedHistorical(@RequestParam String symbol, @RequestParam int days) {
        return historicalService.getParsedHistoricalData(symbol, days);
    }
}