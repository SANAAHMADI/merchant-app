package com.sana;

import com.sana.config.AppConfig;
import com.sana.datasource.merchant.ActivationCsvDataSource;
import com.sana.datasource.merchant.ActivationDataSource;
import com.sana.datasource.merchant.RegistrationCsvDataSource;
import com.sana.datasource.merchant.RegistrationDataSource;
import com.sana.service.merchant.*;
import com.sana.exception.mechant.*;
import com.sana.service.merchant.CsvIdGenerator;

import java.io.IOException;

public class MerchantApp {

    static void main() throws IOException {

        CsvIdGenerator registrationIdGenerator =
                new CsvIdGenerator(AppConfig.REGISTRATION_FILE);

        CsvIdGenerator activationIdGenerator =
                new CsvIdGenerator(AppConfig.ACTIVATION_FILE);

        RegistrationDataSource registrationDataSource = new RegistrationCsvDataSource(AppConfig.REGISTRATION_FILE);
        ActivationDataSource activationDataSource = new ActivationCsvDataSource(AppConfig.ACTIVATION_FILE);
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