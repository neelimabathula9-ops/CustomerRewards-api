package com.cap.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cap.dto.CustomerDTO;
import com.cap.service.RewardService;

@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardService rewardsService;
    public RewardsController(RewardService rewardsService) {
        this.rewardsService = rewardsService;
    }
    @GetMapping("/customers/{customerId}")
    public ResponseEntity<CustomerDTO> getCustomerRewards(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                rewardsService.calculateRewards(customerId));
    }
}