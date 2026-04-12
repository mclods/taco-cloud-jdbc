package com.mclods.taco_cloud_jdbc.services;

import com.mclods.taco_cloud_jdbc.domain.Taco;

public interface TacoService {
    Taco saveTaco(int orderId, Taco taco);
}
