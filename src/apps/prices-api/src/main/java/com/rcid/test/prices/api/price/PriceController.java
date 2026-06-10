package com.rcid.test.prices.api.price;

import com.rcid.test.prices.domain.port.in.GetPriceUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
@Tag(name = "Prices", description = "API para la consulta de precios de productos")
public class PriceController {

    private final GetPriceUseCase getPriceUseCase;
    private final PriceApiMapper mapper;

    @Operation(
            summary = "Consultar precio aplicable",
            description = "Devuelve el precio con mayor prioridad para un producto, cadena y fecha determinados.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Precio encontrado",
                            content = @Content(schema = @Schema(implementation = PriceResponse.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "No se encontró un precio aplicable para los criterios proporcionados"
                    )
            }
    )
    @GetMapping
    public ResponseEntity<PriceResponse> getPrice(
            @Parameter(description = "Fecha de aplicación (ISO DATE_TIME)", example = "2020-06-14T10:00:00")
            @RequestParam("applicationDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate,
            @Parameter(description = "ID del producto", example = "35455")
            @RequestParam("productId") Long productId,
            @Parameter(description = "ID de la cadena (Brand)", example = "1")
            @RequestParam("brandId") Long brandId) {

        return getPriceUseCase.getPrice(applicationDate, productId, brandId)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
