package com.sana.datasource.merchant;

import com.sana.model.merchant.Activation;

import java.util.List;

public interface ActivationDataSource {

    void save(Activation activation);

    void update(Activation updateActivation);

    List<Activation> findAll();

    void deleteById(Long activationId);
}
