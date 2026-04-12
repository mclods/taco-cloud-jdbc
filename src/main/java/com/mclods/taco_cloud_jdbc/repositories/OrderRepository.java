package com.mclods.taco_cloud_jdbc.repositories;

import com.mclods.taco_cloud_jdbc.domain.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
