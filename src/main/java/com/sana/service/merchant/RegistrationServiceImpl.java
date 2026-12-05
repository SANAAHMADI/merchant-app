package com.sana.service.merchant;

import com.sana.datasource.merchant.RegistrationDataSource;
import com.sana.enums.merchant.Status;
import com.sana.exception.mechant.GeneralExceptionHandler;
import com.sana.model.merchant.Registration;

import java.util.List;

public class RegistrationServiceImpl implements RegistrationService{

    private final RegistrationDataSource registrationDataSource;
    private final GeneralExceptionHandler registrationValidator;
    private final RandomGenerator randomGenerator;

    public RegistrationServiceImpl(
            RegistrationDataSource registrationDataSource,
            GeneralExceptionHandler registrationValidator,
            RandomGenerator randomIdGenerator
    ) {
        this.registrationDataSource = registrationDataSource;
        this.registrationValidator = registrationValidator;
        this.randomGenerator = randomIdGenerator;
    }

    
    @Override
    public void registerMerchant(String merchantName, String ownerName) {

        registrationValidator.validate(merchantName, ownerName);

        Long registrationId = (long) randomGenerator.nextInt();

        Registration registration = new Registration(
                registrationId,
                merchantName,
                ownerName,
                Status.PENDING
        );

        registrationDataSource.save(registration);

    }

    @Override
    public void changeStatus(Long registrationId, Status destinationStatus) {
        List<Registration> registrations =
                registrationDataSource.findAll();

        Registration registration = null;

        for (Registration item : registrations) {
            if (item.getId().equals(registrationId)) {
                registration = item;
                break;
            }
        }

        if (registration == null) {
            System.out.println("Registration not found!");
            return;
        }

        registration.setStatus(destinationStatus);

        registrationDataSource.update(registration);

        System.out.println("Registration status changed to: " + destinationStatus);
    }

    @Override
    public List<Registration> viewRegistrationList() {
        return registrationDataSource.findAll();
    }

    @Override
    public void deleteRegistration(Long registrationId) {

        List<Registration> registrations =
                registrationDataSource.findAll();

        boolean exists = false;

        for (Registration registration : registrations) {
            if (registration.getId().equals(registrationId)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("Registration not found!");
            return;
        }

        registrationDataSource.deleteById(registrationId);

        System.out.println("Registration deleted successfully!");
    }
}
