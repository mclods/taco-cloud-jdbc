package com.mclods.taco_cloud.services;

import com.mclods.taco_cloud.domain.TacoOrder;

public interface OrderService {
    TacoOrder saveOrder(TacoOrder tacoOrder);
}
