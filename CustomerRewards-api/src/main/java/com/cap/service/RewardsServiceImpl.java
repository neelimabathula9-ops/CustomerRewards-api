package com.cap.service;


	import java.math.BigDecimal;
	import java.time.YearMonth;
	import java.util.List;
	import java.util.Map;
	import java.util.Objects;
	import java.util.TreeMap;
	import java.util.stream.Collectors;

	import org.springframework.stereotype.Service;
	import org.springframework.transaction.annotation.Transactional;

import com.cap.dto.CustomerDTO;
import com.cap.dto.MonthlyReward;
import com.cap.entity.TransactionEntity;
import com.cap.exeception.CustomerNotFoundException;
import com.cap.exeception.InvalidTransactionException;
import com.cap.repository.CustomerRepo;
import com.cap.repository.TransactionRepo;

	@Service
	public class RewardsServiceImpl implements RewardService {

	    private static final BigDecimal LOWER_THRESHOLD = BigDecimal.valueOf(50);
	    private static final BigDecimal UPPER_THRESHOLD = BigDecimal.valueOf(100);
	    private static final int ONE_POINT = 1;
	    private static final int TWO_POINTS = 2;

	    private final CustomerRepo customerRepository;
	    private final TransactionRepo transactionRepository;

	   
	    public RewardsServiceImpl(
	            CustomerRepo customerRepository,
	            TransactionRepo transactionRepository) {

	        this.customerRepository = customerRepository;
	        this.transactionRepository = transactionRepository;
	    }

	   
	    @Override
	    @Transactional(readOnly = true)
	    public CustomerDTO calculateRewards(Long customerId) {

	        if (customerId == null || customerId <= 0) {
	            throw new InvalidTransactionException(
	                    "Customer ID must be a positive number.");
	        }

	        var customer = customerRepository.findById(customerId)
	                .orElseThrow(() -> new CustomerNotFoundException(
	                        "Customer not found with ID: " + customerId));

	        List<TransactionEntity> transactions =
	                transactionRepository.findByCustomerId(customerId);

	        Map<YearMonth, Integer> monthlyPoints = transactions.stream()
	                .filter(Objects::nonNull)
	                .collect(Collectors.groupingBy(
	                        transaction -> YearMonth.from(
	                                transaction.getTransactionDate()),
	                        TreeMap::new,
	                        Collectors.summingInt(
	                                transaction -> calculatePoints(
	                                        transaction.getAmount()))));

	        List<MonthlyReward> monthlyRewards = monthlyPoints.entrySet()
	                .stream()
	                .map(entry -> new MonthlyReward(
	                        entry.getKey().toString(),
	                        entry.getValue()))
	                .toList();

	        int totalPoints = monthlyRewards.stream()
	                .mapToInt(MonthlyReward::points)
	                .sum();

	        return new CustomerDTO(
	                customer.getId(),
	                customer.getName(),
	                monthlyRewards,
	                totalPoints);
	    }

	    int calculatePoints(BigDecimal amount) {

	        if (amount == null || amount.signum() < 0) {
	            throw new InvalidTransactionException(
	                    "Transaction amount cannot be negative.");
	        }

	        if (amount.compareTo(LOWER_THRESHOLD) <= 0) {
	            return 0;
	        }

	        if (amount.compareTo(UPPER_THRESHOLD) <= 0) {
	            return amount
	                    .subtract(LOWER_THRESHOLD)
	                    .intValue();
	        }

	        int pointsBetween50And100 = UPPER_THRESHOLD
	                .subtract(LOWER_THRESHOLD)
	                .intValue() * ONE_POINT;

	        int pointsAbove100 = amount
	                .subtract(UPPER_THRESHOLD)
	                .intValue() * TWO_POINTS;

	        return pointsBetween50And100 + pointsAbove100;
	    }
	
}
