package com.rcid.test.prices.domain.service;

import com.rcid.test.core.events.model.DomainEvent;
import com.rcid.test.core.events.port.out.EventBus;
import com.rcid.test.prices.domain.model.Price;
import com.rcid.test.prices.domain.port.in.GetPriceUseCase;
import com.rcid.test.prices.domain.port.out.PriceRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class PriceService implements GetPriceUseCase {

    private final PriceRepository priceRepository;
    private final EventBus eventBus;

    @Override
    public Optional<Price> getPrice(LocalDateTime applicationDate, Long productId, Long brandId) {
        Optional<Price> price = priceRepository.findApplicablePrice(applicationDate, productId, brandId);

        eventBus.publish(DomainEvent.builder()
                .id(UUID.randomUUID().toString())
                .type("PRICE_CONSULTED")
                .payload(price.orElse(null))
                .build());

        return price;
    }
}
