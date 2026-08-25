package com.cap.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cap.entity.TransactionEntity;

public interface TransactionRepo extends JpaRepository<TransactionEntity, Long> {
    List<TransactionEntity> findByCustomerId(Long customerId);


}
