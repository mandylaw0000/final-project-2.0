package com.mandy.project_data_provider.controller;

import org.springframework.web.bind.annotation.*;
import com.mandy.project_data_provider.client.CompanyProfile;
import com.mandy.project_data_provider.service.ProfileService;

@RestController
@RequestMapping("/provider")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    /**
     * GET /provider/profile?symbol=AAPL
     * 獲取公司基本資料
     */
    @GetMapping("/profile")
    public CompanyProfile getProfile(@RequestParam String symbol) {
        return profileService.getProfile(symbol);
    }
}