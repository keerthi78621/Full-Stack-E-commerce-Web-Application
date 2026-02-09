package com.cart.ecom_proj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cart.ecom_proj.service.OrderService;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/order")
public ResponseEntity<String> placeOrder(
        @RequestParam int productId,
        @RequestParam int quantity) {

    orderService.placeOrder(productId, quantity);
    return new ResponseEntity<>("Order placed successfully", HttpStatus.OK);
}
}