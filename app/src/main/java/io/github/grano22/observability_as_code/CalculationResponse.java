package io.github.grano22.observability_as_code;

import org.springframework.lang.NonNull;

import java.math.BigDecimal;

public record CalculationResponse(@NonNull BigDecimal result) {
}
