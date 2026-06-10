package com.rcid.test.prices.api.price;

import com.rcid.test.prices.domain.model.Price;
import org.springframework.stereotype.Component;

@Component
public class PriceApiMapper {

    public PriceResponse toResponse(Price price) {
        if (price == null) return null;
        return PriceResponse.builder()
                .productId(price.getProductId())
                .brandId(price.getBrandId())
                .priceList(price.getPriceList())
                .startDate(price.getStartDate())
                .endDate(price.getEndDate())
                .price(price.getPrice())
                .currency(price.getCurr())
                .build();
    }
}

