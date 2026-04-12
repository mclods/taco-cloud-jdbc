package com.mclods.taco_cloud.services;

import com.mclods.taco_cloud.domain.Taco;

public interface TacoService {
    Taco saveTaco(int orderId, Taco taco);
}
