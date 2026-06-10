package com.rcid.test.prices.api.config;

import com.rcid.test.core.events.port.out.EventBus;
import com.rcid.test.prices.domain.port.in.GetPriceUseCase;
import com.rcid.test.prices.domain.port.out.PriceRepository;
import com.rcid.test.prices.domain.service.PriceService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PriceBeanConfig {

    @Bean
    public GetPriceUseCase getPriceUseCase(PriceRepository priceRepository, EventBus eventBus) {
        return new PriceService(priceRepository, eventBus);
    }
}
