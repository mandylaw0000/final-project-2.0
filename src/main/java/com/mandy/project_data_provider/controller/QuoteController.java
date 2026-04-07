package com.mandy.project_data_provider.controller;


import org.springframework.web.bind.annotation.*;
import com.mandy.project_data_provider.client.QuoteResponse;
import com.mandy.project_data_provider.service.QuoteService;

/**
 * 報價 API 控制器
 * 提供 RESTful 接口給前端呼叫
 */
@RestController
@RequestMapping("/provider")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    /**
     * GET /provider/quote?symbol=AAPL
     * 獲取股票即時報價
     */
    @GetMapping("/quote")
    public QuoteResponse getQuote(@RequestParam String symbol) {
        return quoteService.getQuote(symbol);
    }
}