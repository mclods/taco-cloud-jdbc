package com.mclods.taco_cloud_jdbc.repositories;

import com.mclods.taco_cloud_jdbc.domain.TacoIngredient;

public interface TacoIngredientRepository {
    TacoIngredient save(TacoIngredient tacoIngredient);
}
