package com.rcid.test.prices.api.price;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
@Schema(description = "Respuesta detallada de la consulta de precio")
public class PriceResponse {
    @Schema(description = "ID del producto", example = "35455")
    Long productId;
    @Schema(description = "ID de la cadena (brand)", example = "1")
    Long brandId;
    @Schema(description = "ID de la tarifa aplicada", example = "1")
    Long priceList;
    @Schema(description = "Fecha de inicio de aplicación", example = "2020-06-14T00:00:00")
    LocalDateTime startDate;
    @Schema(description = "Fecha de fin de aplicación", example = "2020-12-31T23:59:59")
    LocalDateTime endDate;
    @Schema(description = "Precio final de venta", example = "35.50")
    BigDecimal price;
    @Schema(description = "Código de la moneda (ISO)", example = "EUR")
    String currency;
}
