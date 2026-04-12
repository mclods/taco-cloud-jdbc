package com.mclods.taco_cloud.services.impl;

import com.mclods.taco_cloud.domain.Taco;
import com.mclods.taco_cloud.repositories.TacoRepository;
import com.mclods.taco_cloud.services.TacoService;
import org.springframework.stereotype.Service;

@Service
public class TacoServiceImpl implements TacoService {
    private final TacoRepository tacoRepository;

    public TacoServiceImpl(TacoRepository tacoRepository) {
        this.tacoRepository = tacoRepository;
    }

    @Override
    public Taco saveTaco(int orderId, Taco taco) {
        return tacoRepository.save(orderId, taco);
    }
}
