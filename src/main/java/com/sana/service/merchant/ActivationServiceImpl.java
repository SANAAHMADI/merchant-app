package com.sana.service.merchant;

import com.sana.datasource.merchant.ActivationDataSource;

import com.sana.datasource.merchant.RegistrationDataSource;
import com.sana.enums.merchant.Status;
import com.sana.exception.mechant.GeneralExceptionHandler;
import com.sana.dto.merchant.ActivationRequestDto;
import com.sana.model.merchant.Activation;
import com.sana.model.merchant.Registration;
import com.sana.util.CsvIdGenerator;

import java.util.List;

public class ActivationServiceImpl implements ActivationService {

    private final ActivationDataSource activationDataSource;
    private final GeneralExceptionHandler generalValidator;
    private final CsvIdGenerator idGenerator;
    private final RegistrationDataSource registrationDataSource;

    public ActivationServiceImpl(
            ActivationDataSource activationDataSource,
            GeneralExceptionHandler activationValidator,
            CsvIdGenerator idGenerator, RegistrationDataSource registrationDataSource) {
        this.activationDataSource = activationDataSource;
        this.generalValidator = activationValidator;
        this.idGenerator = idGenerator;
        this.registrationDataSource = registrationDataSource;
    }

    @Override
    public void createActivationForMerchant(ActivationRequestDto request) {

        generalValidator.validateName(
                request.getMerchantName(), "Merchant name"
        );

        generalValidator.validateName(
                request.getOwnerName(), "Owner name"
        );

        List<Registration> registrations = registrationDataSource.findAll();

        Registration registration = null;

        for (Registration item : registrations) {

            if (item.getMerchantName().equalsIgnoreCase(request.getMerchantName())
                    && item.getOwnerName().equalsIgnoreCase(request.getOwnerName())) {

                registration = item;
                break;
            }
        }

        if (registration == null) {
            throw new IllegalArgumentException("Registration not found!");
        }

        if (registration.getStatus() != Status.APPROVED) {
            throw new IllegalArgumentException(
                    "Registration must be approved before activation!"
            );
        }

        Long activationId = idGenerator.nextId();

        Activation activation = new Activation(
                activationId,
                registration.getMerchantName(),
                registration.getOwnerName(),
                Status.PENDING
        );

        activationDataSource.save(activation);

    }

    @Override
    public void changeStatus(Long activationId, Status destinationStatus) {
        List<Activation> activations =
                activationDataSource.findAll();

        Activation activation = null;

        for (Activation item : activations) {

            if (item.getId().equals(activationId)) {
                activation = item;
                break;
            }
        }

        if (activation == null) {
            System.out.println("Activation not found!");
            return;
        }

        if (activation.getStatus() == destinationStatus) {
            throw new IllegalArgumentException(
                    "Activation is already in " + destinationStatus + " status!"
            );
        }

        activation.setStatus(destinationStatus);

        activationDataSource.update(activation);

        System.out.println("Activation status changed to: " + destinationStatus);
    }

    @Override
    public List<Activation> viewActivationList() {
        return activationDataSource.findAll();

    }

    @Override
    public void deleteActivation(Long activationId) {

        List<Activation> activations =
                activationDataSource.findAll();

        boolean exists = false;

        for (Activation activation : activations) {
            if (activation.getId().equals(activationId)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("Activation not found!");
            return;
        }

        activationDataSource.deleteById(activationId);

        System.out.println("Activation deleted successfully!");
    }
}
