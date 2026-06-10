package com.rcid.test.prices.domain.port.in;

import com.rcid.test.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface GetPriceUseCase {
    Optional<Price> getPrice(LocalDateTime applicationDate, Long productId, Long brandId);
}

