package com.sana.model.merchant;

import com.sana.enums.merchant.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class Registration {

    @NotNull
    @Positive
    private final Long id;

    @NotBlank
    private final String merchantName;

    @NotBlank
    private final String ownerName;

    @NotNull
    private Status status;

    public Registration(Long id, String merchantName, String ownerName, Status status) {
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
        return "Registration{" +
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