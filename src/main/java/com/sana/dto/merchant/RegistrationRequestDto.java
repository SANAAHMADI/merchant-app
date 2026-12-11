
package com.sana.dto.merchant;

import jakarta.validation.constraints.NotBlank;

public class RegistrationRequestDto {

    @NotBlank
    private final String merchantName;

    @NotBlank
    private final String ownerName;

    public RegistrationRequestDto(String merchantName, String ownerName) {
        this.merchantName = merchantName;
        this.ownerName = ownerName;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public String getOwnerName() {
        return ownerName;
    }
}
