package com.estantelivre.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LibraryCreateRequest(
    @NotBlank
    String name,

    @NotBlank
    String qrCode,

    @NotBlank
    String street,

    @NotBlank
    String number,

    String complement,

    @NotBlank
    String neighborhood,

    @NotBlank
    String city,

    @NotBlank
    @Size(min = 2, max = 2)
    String state,

    @NotBlank
    String zipCode,

    @NotNull
    @Digits(integer = 2, fraction = 8)
    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    BigDecimal latitude,

    @NotNull
    @Digits(integer = 3, fraction = 8)
    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    BigDecimal longitude
) {}
