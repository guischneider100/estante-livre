package com.estantelivre.dto;

import java.math.BigDecimal;

public record LibraryResponse(
    Long id,
    String name,
    String street,
    String number,
    String complement,
    String neighborhood,
    String city,
    String state,
    String zipCode,
    BigDecimal latitude,
    BigDecimal longitude
) {}
