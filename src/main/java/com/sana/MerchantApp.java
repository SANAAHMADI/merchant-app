package com.sana;

import com.sana.datasource.merchant.ActivationCsvDataSource;
import com.sana.datasource.merchant.ActivationDataSource;
import com.sana.datasource.merchant.RegistrationCsvDataSource;
import com.sana.datasource.merchant.RegistrationDataSource;
import com.sana.service.merchant.*;
import com.sana.exception.mechant.*;
import com.sana.service.merchant.RandomGenerator;

public class MerchantApp {

    static void main() {
        RegistrationDataSource registrationDataSource = new RegistrationCsvDataSource();
        ActivationDataSource activationDataSource = new ActivationCsvDataSource();
        GeneralExceptionHandler generalValidator = new GeneralExceptionHandler();
        RandomGenerator randomGenerator =new RandomGenerator();


        RegistrationService registrationService = new RegistrationServiceImpl(
                registrationDataSource,
                generalValidator,
                randomGenerator
        );
        ActivationService activationService = new ActivationServiceImpl(
                activationDataSource,
                generalValidator,
                randomGenerator
        );
        MerchantMenu menu = new MerchantMenu(registrationService, activationService);
        menu.displayMenu();
    }
}