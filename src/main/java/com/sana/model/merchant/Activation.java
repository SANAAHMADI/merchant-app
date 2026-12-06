package com.sana.model.merchant;

import com.sana.enums.merchant.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class Activation {

    @jakarta.validation.constraints.NotNull
    @Positive
    private final Long id;

    @NotBlank
    private final String merchantName;

    @NotBlank
    private final String ownerName;

    @NotNull
    private Status status;

    public Activation(Long id, String merchantName, String ownerName, @NotNull Status status) {
        this.id = id;
        this.merchantName = merchantName;
        this.ownerName = ownerName;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public @NotNull Status getStatus() {
        return status;
    }


    @Override
    public String toString() {
        return "Activation{" +
                "id=" + id +
                ", merchantName='" + merchantName + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", approved=" + status +
                '}';
    }

    public void setStatus(Status destinationStatus) {
        this.status = destinationStatus;
    }
}
