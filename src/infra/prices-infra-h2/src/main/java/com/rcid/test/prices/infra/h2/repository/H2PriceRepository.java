package com.rcid.test.prices.infra.h2.repository;

import com.rcid.test.prices.domain.model.Price;
import com.rcid.test.prices.domain.port.out.PriceRepository;
import com.rcid.test.prices.infra.h2.mapper.PriceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class H2PriceRepository implements PriceRepository {

    private final SpringDataPriceRepository repository;
    private final PriceMapper mapper;

    @Override
    public Optional<Price> findApplicablePrice(LocalDateTime applicationDate, Long productId, Long brandId) {
        return repository.findApplicablePrices(applicationDate, productId, brandId)
                .stream()
                .findFirst()
                .map(mapper::toDomain);
    }
}

