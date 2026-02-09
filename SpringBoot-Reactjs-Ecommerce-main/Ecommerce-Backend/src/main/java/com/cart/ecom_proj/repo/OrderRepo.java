package com.cart.ecom_proj.repo;

import com.cart.ecom_proj.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Integer> {
}