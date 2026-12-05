package com.sana.service.merchant;

import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Activation;

import java.util.List;

public interface ActivationService {

    void createActivationForMerchant(String merchantName, String ownerName);

    void changeStatus(Long activationId6, Status destinationStatus);

    List<Activation> viewActivationList();

    void deleteActivation(Long activationId);

}
