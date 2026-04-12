package com.mclods.taco_cloud.repositories;

import com.mclods.taco_cloud.domain.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
