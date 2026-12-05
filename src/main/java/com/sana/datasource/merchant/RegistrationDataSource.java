package com.sana.datasource.merchant;

import com.sana.model.merchant.Registration;

import java.util.List;

public interface RegistrationDataSource {

    void save(Registration registration);

    void update(Registration updatedRegistration);

    List<Registration> findAll();

    void deleteById(Long registrationId);
}
