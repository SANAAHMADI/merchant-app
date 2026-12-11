package com.sana;

import com.sana.config.merchant.MerchantConfig;
import com.sana.datasource.merchant.ActivationCsvDataSource;
import com.sana.datasource.merchant.ActivationDataSource;
import com.sana.datasource.merchant.RegistrationCsvDataSource;
import com.sana.datasource.merchant.RegistrationDataSource;
import com.sana.service.merchant.*;
import com.sana.exception.mechant.*;
import com.sana.util.CsvIdGenerator;

import java.io.IOException;

public class MerchantApp {

    static void main() throws IOException {

        CsvIdGenerator registrationIdGenerator =
                new CsvIdGenerator(MerchantConfig.REGISTRATION_FILE);

        CsvIdGenerator activationIdGenerator =
                new CsvIdGenerator(MerchantConfig.ACTIVATION_FILE);

        RegistrationDataSource registrationDataSource = new RegistrationCsvDataSource(MerchantConfig.REGISTRATION_FILE);
        ActivationDataSource activationDataSource = new ActivationCsvDataSource(MerchantConfig.ACTIVATION_FILE);

        GeneralExceptionHandler generalValidator = new GeneralExceptionHandler();

        RegistrationService registrationService = new RegistrationServiceImpl(
                registrationDataSource,
                generalValidator,
                registrationIdGenerator
        );
        ActivationService activationService = new ActivationServiceImpl(
                activationDataSource,
                generalValidator,
                activationIdGenerator,
                registrationDataSource
        );

        MerchantMenu menu = new MerchantMenu(registrationService, activationService, generalValidator);
        menu.displayMenu();
    }
}