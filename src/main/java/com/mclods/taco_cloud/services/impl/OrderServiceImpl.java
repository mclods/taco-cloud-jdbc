package com.mclods.taco_cloud.services.impl;

import com.mclods.taco_cloud.domain.TacoOrder;
import com.mclods.taco_cloud.repositories.OrderRepository;
import com.mclods.taco_cloud.services.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public TacoOrder saveOrder(TacoOrder tacoOrder) {
        return orderRepository.save(tacoOrder);
    }
}
