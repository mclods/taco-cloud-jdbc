package com.mclods.taco_cloud_jdbc.repositories;

import com.mclods.taco_cloud_jdbc.domain.Taco;

public interface TacoRepository {
    Taco save(int orderId, Taco taco);
}
