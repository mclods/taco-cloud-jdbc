package com.mclods.taco_cloud_jdbc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TacoIngredient {
    private int tacoId;

    private String ingredientId;
}
