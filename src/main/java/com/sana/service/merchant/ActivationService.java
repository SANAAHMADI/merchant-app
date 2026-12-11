package com.sana.service.merchant;

import com.sana.dto.merchant.ActivationRequestDto;
import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Activation;

import java.util.List;

public interface ActivationService {

    void createActivationForMerchant(ActivationRequestDto requestDto);

    void changeStatus(Long activationId, Status destinationStatus);

    List<Activation> viewActivationList();

    void deleteActivation(Long activationId);

}
