package com.example.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.security.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
