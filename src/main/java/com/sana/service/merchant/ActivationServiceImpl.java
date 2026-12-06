package com.sana.service.merchant;

import com.sana.datasource.merchant.ActivationDataSource;

import com.sana.enums.merchant.Status;
import com.sana.exception.mechant.GeneralExceptionHandler;
import com.sana.dto.ActivationRequestDto;
import com.sana.model.merchant.Activation;

import java.util.List;

public class ActivationServiceImpl implements ActivationService {

    private final ActivationDataSource activationDataSource;
    private final GeneralExceptionHandler generalValidator;
    private final CsvIdGenerator idGenerator;

    public ActivationServiceImpl(
            ActivationDataSource activationDataSource,
            GeneralExceptionHandler activationValidator,
            CsvIdGenerator idGenerator) {
        this.activationDataSource = activationDataSource;
        this.generalValidator = activationValidator;
        this.idGenerator = idGenerator;
    }

    @Override
    public void createActivationForMerchant(ActivationRequestDto request) {

            generalValidator.validateName(request.getMerchantName(), request.getOwnerName());

            Long activationId = idGenerator.nextId();

            Activation activation = new Activation(
                    activationId,
                    request.getMerchantName(),
                    request.getOwnerName(),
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
