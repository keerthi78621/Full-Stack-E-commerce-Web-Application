package com.cart.ecom_proj.service;

import com.cart.ecom_proj.model.Order;
import com.cart.ecom_proj.model.Product;
import com.cart.ecom_proj.repo.OrderRepo;
import com.cart.ecom_proj.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;

    public void placeOrder(int productId, int quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Out of stock");
        }

        product.setStockQuantity(product.getStockQuantity() - quantity);

        if (product.getStockQuantity() <= 0) {
            product.setProductAvailable(false);
        }

        productRepo.save(product);

        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(quantity);

        orderRepo.save(order);
    }
}