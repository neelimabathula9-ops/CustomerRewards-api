package com.cap.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.cap.entity.CustomerEntity;


public interface CustomerRepo extends JpaRepository<CustomerEntity, Long>  {



}
