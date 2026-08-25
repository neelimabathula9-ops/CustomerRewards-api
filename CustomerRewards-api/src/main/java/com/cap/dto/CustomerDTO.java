package com.cap.dto;

import java.util.List;

public record CustomerDTO (

	        Long customerId,
	        String customerName,
	        List<MonthlyReward> monthlyRewards,
	        int totalPoints) {
	
}
