package com.mandy.project_data_provider.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Finnhub API 客戶端 負責呼叫 Finnhub 的各種 API 端點
 */
@Component
public class FinnhubClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${finnhub.api-key}")
    private String apiKey;

    private static final String BASE_URL = "https://finnhub.io/api/v1";

    public FinnhubClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * 獲取股票即時報價
     * 
     * @param symbol 股票代號，例如 AAPL
     * @return QuoteResponse 包含當前股價、漲跌等資訊
     * 
     *         API 回應範例： { "c": 175.84, // 當前股價 "d": 1.23, // 漲跌金額 "dp": 0.71, // 漲跌百分比 "h": 176.50, // 當日最高 "l": 175.00, // 當日最低 "o": 175.50, // 開盤價 "pc": 174.61 // 前一日收盤價 }
     */
    public QuoteResponse getQuote(String symbol) {
        String url = String.format("%s/quote?symbol=%s&token=%s", BASE_URL,
                symbol, apiKey);

        try {
            String json = restTemplate.getForObject(url, String.class);
            JsonNode node = objectMapper.readTree(json);

            QuoteResponse response = new QuoteResponse();
            response.setCurrentPrice(node.get("c").asDouble());
            response.setChange(node.get("d").asDouble());
            response.setChangePercent(node.get("dp").asDouble());
            response.setHigh(node.get("h").asDouble());
            response.setLow(node.get("l").asDouble());
            response.setOpen(node.get("o").asDouble());
            response.setPreviousClose(node.get("pc").asDouble());

            return response;
        } catch (Exception e) {
            throw new RuntimeException("獲取報價失敗: " + symbol, e);
        }
    }

    // 方法2：獲取公司基本資料（新增）
    public CompanyProfile getCompanyProfile(String symbol) {
        String url = String.format("%s/stock/profile2?symbol=%s&token=%s",
                BASE_URL, symbol, apiKey);

        try {
            String json = restTemplate.getForObject(url, String.class);
            JsonNode node = objectMapper.readTree(json);

            CompanyProfile profile = new CompanyProfile();
            profile.setCountry(
                    node.has("country") ? node.get("country").asText() : null);
            profile.setCurrency(
                    node.has("currency") ? node.get("currency").asText()
                            : null);
            profile.setExchange(
                    node.has("exchange") ? node.get("exchange").asText()
                            : null);
            profile.setFinnhubIndustry(node.has("finnhubIndustry")
                    ? node.get("finnhubIndustry").asText()
                    : null);
            profile.setIpo(node.has("ipo") ? node.get("ipo").asText() : null);
            profile.setLogo(
                    node.has("logo") ? node.get("logo").asText() : null);
            profile.setMarketCapitalization(node.has("marketCapitalization")
                    ? node.get("marketCapitalization").asDouble()
                    : 0.0);
            profile.setName(
                    node.has("name") ? node.get("name").asText() : null);
            profile.setPhone(
                    node.has("phone") ? node.get("phone").asText() : null);
            profile.setShareOutstanding(node.has("shareOutstanding")
                    ? node.get("shareOutstanding").asDouble()
                    : 0.0);
            profile.setTicker(
                    node.has("ticker") ? node.get("ticker").asText() : null);
            profile.setWeburl(
                    node.has("weburl") ? node.get("weburl").asText() : null);

            return profile;
        } catch (Exception e) {
            throw new RuntimeException("獲取公司資料失敗: " + symbol, e);
        }
    }
}
