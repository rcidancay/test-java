package com.rcid.test.prices.domain.service;

import com.rcid.test.core.events.port.out.EventBus;
import com.rcid.test.prices.domain.model.Price;
import com.rcid.test.prices.domain.port.out.PriceRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    @Mock
    private PriceRepository priceRepository;

    @Mock
    private EventBus eventBus;

    @InjectMocks
    private PriceService priceService;

    @Test
    @DisplayName("Should return price and publish event when price is found")
    void shouldReturnPriceAndPublishEvent() {
        // Given
        LocalDateTime now = LocalDateTime.now();
        Long productId = 35455L;
        Long brandId = 1L;
        Price mockPrice = Price.builder()
                .productId(productId)
                .brandId(brandId)
                .price(new BigDecimal("35.50"))
                .curr("EUR")
                .build();

        when(priceRepository.findApplicablePrice(now, productId, brandId))
                .thenReturn(Optional.of(mockPrice));

        // When
        Optional<Price> result = priceService.getPrice(now, productId, brandId);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getPrice()).isEqualTo(new BigDecimal("35.50"));

        verify(priceRepository).findApplicablePrice(now, productId, brandId);
        verify(eventBus).publish(argThat(event ->
            "PRICE_CONSULTED".equals(event.getType()) && mockPrice.equals(event.getPayload())
        ));
    }

    @Test
    @DisplayName("Should return empty and publish event with null payload when price is not found")
    void shouldReturnEmptyWhenPriceNotFound() {
        // Given
        LocalDateTime now = LocalDateTime.now();
        Long productId = 999L;
        Long brandId = 1L;

        when(priceRepository.findApplicablePrice(now, productId, brandId))
                .thenReturn(Optional.empty());

        // When
        Optional<Price> result = priceService.getPrice(now, productId, brandId);

        // Then
        assertThat(result).isEmpty();

        verify(priceRepository).findApplicablePrice(now, productId, brandId);
        verify(eventBus).publish(argThat(event ->
            "PRICE_CONSULTED".equals(event.getType()) && event.getPayload() == null
        ));
    }

    @Test
    @DisplayName("Should handle repository exception gracefully")
    void shouldHandleRepositoryException() {
        // Given
        LocalDateTime now = LocalDateTime.now();
        Long productId = 35455L;
        Long brandId = 1L;

        when(priceRepository.findApplicablePrice(any(), any(), any()))
                .thenThrow(new RuntimeException("Database error"));

        // When / Then
        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class, () ->
            priceService.getPrice(now, productId, brandId)
        );

        // Verificamos que NO se publique evento si hay error (dependiendo de la lógica deseada)
        verify(eventBus, never()).publish(any());
    }
}
