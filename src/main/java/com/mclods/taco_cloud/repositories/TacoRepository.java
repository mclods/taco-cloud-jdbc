package com.mclods.taco_cloud.repositories;

import com.mclods.taco_cloud.domain.Taco;

public interface TacoRepository {
    Taco save(int orderId, Taco taco);
}
