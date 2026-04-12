package com.mclods.taco_cloud.services.impl;

import com.mclods.taco_cloud.domain.TacoIngredient;
import com.mclods.taco_cloud.repositories.TacoIngredientRepository;
import com.mclods.taco_cloud.services.TacoIngredientService;
import org.springframework.stereotype.Service;

@Service
public class TacoIngredientServiceImpl implements TacoIngredientService {
    private final TacoIngredientRepository tacoIngredientRepository;

    public TacoIngredientServiceImpl(TacoIngredientRepository tacoIngredientRepository) {
        this.tacoIngredientRepository = tacoIngredientRepository;
    }

    @Override
    public TacoIngredient saveTacoIngredient(TacoIngredient tacoIngredient) {
        return tacoIngredientRepository.save(tacoIngredient);
    }
}
