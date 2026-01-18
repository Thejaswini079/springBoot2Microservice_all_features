package com.order.service;

import com.order.entity.Orders;
import com.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    /**
     * @return
     */
    @Override
    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * @param newOrder
     * @return
     */
    @Override
    public Orders createOrder(Orders newOrder) {
        return orderRepository.save(newOrder);
    }
}
