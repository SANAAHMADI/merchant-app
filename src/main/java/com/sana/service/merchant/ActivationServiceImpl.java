package com.sana.service.merchant;

import com.sana.datasource.merchant.ActivationDataSource;
import com.sana.enums.merchant.Status;
import com.sana.exception.mechant.GeneralExceptionHandler;
import com.sana.model.merchant.Activation;

import java.util.List;

public class ActivationServiceImpl implements ActivationService {

    private final ActivationDataSource activationDataSource;
    private final GeneralExceptionHandler generalValidator;
    private final RandomGenerator randomGenerator;

    public ActivationServiceImpl(
            ActivationDataSource activationDataSource,
            GeneralExceptionHandler activationValidator,
            RandomGenerator randomIdGenerator) {
        this.activationDataSource = activationDataSource;
        this.generalValidator = activationValidator;
        this.randomGenerator = randomIdGenerator;
    }

    @Override
    public void createActivationForMerchant(String merchantName, String ownerName) {

        generalValidator.validate(merchantName, ownerName);

        Long activationId = (long) randomGenerator.nextInt();

        Activation activation = new Activation(
                activationId,
                merchantName,
                ownerName,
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
