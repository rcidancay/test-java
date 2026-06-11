package com.rcid.test.prices.api.price;

import com.rcid.test.prices.domain.model.Price;
import org.springframework.stereotype.Component;

@Component
public class PriceApiMapper {

    public PriceResponse toResponse(Price price) {
        if (price == null) {
            return null;
        }
        return new PriceResponse(
                price.getProductId(),
                price.getBrandId(),
                price.getPriceList(),
                price.getStartDate(),
                price.getEndDate(),
                price.getPrice(),
                price.getCurr()
        );
    }
}
