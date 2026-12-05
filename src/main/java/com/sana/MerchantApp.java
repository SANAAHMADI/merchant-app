package com.sana;

import com.sana.datasource.*;
import com.sana.service.merchant.*;
import com.sana.exception.mechant.*;

public class MerchantApp {

    static void main() {
        RegistrationDataSource registrationDataSource = new RegistrationCsvDataSource();
        ActivationDataSource activationDataSource = new ActivationCsvDataSource();
        GeneralExceptionHandler generalValidator = new GeneralExceptionHandler();

        RegistrationService registrationService = new RegistrationServiceImpl(
                registrationDataSource,
                generalValidator
        );
        ActivationService activationService = new ActivationServiceImpl(
                activationDataSource,
                generalValidator
        );
        MerchantMenu menu = new MerchantMenu(registrationService, activationService);
        menu.displayMenu();
    }
}