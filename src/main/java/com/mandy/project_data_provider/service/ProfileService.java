package com.mandy.project_data_provider.service;

import org.springframework.stereotype.Service;
import com.mandy.project_data_provider.client.CompanyProfile;
import com.mandy.project_data_provider.client.FinnhubClient;

/**
 * 公司資料服務
 */
@Service
public class ProfileService {

  private final FinnhubClient finnhubClient;

  public ProfileService(FinnhubClient finnhubClient) {
    this.finnhubClient = finnhubClient;
  }

  public CompanyProfile getProfile(String symbol) {
    return finnhubClient.getCompanyProfile(symbol);
  }
}
