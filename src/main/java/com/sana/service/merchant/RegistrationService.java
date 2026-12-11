package com.sana.service.merchant;

import com.sana.dto.merchant.RegistrationRequestDto;
import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Registration;

import java.util.List;

public interface RegistrationService {

    void registerMerchant(RegistrationRequestDto requestDto);

    void changeStatus(Long registrationId, Status destinationStatus);

    List<Registration> viewRegistrationList();

    void deleteRegistration(Long registrationId);
}
