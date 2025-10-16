package io.github.grano22.observability_as_code.PrimeNumbers;

import io.github.grano22.observability_as_code.CalculationResponse;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.InvalidParameterException;

@RestController
@RequestMapping("/api/v1/prime-numbers")
public class PrimeNumberController {
    private final NaivePrimeNumberCalculator naivePrimeNumberCalculator;
    private final SlightlyOptimizedPrimeNumberCalculator slightlyOptimizedPrimeNumberCalculator;
    private final MostOptimizedPrimeNumberCalculator  mostOptimizedPrimeNumberCalculator;

    public PrimeNumberController(
            NaivePrimeNumberCalculator naivePrimeNumberCalculator,
            SlightlyOptimizedPrimeNumberCalculator slightlyOptimizedPrimeNumberCalculator, MostOptimizedPrimeNumberCalculator mostOptimizedPrimeNumberCalculator
    ) {
        this.naivePrimeNumberCalculator = naivePrimeNumberCalculator;
        this.slightlyOptimizedPrimeNumberCalculator = slightlyOptimizedPrimeNumberCalculator;
        this.mostOptimizedPrimeNumberCalculator = mostOptimizedPrimeNumberCalculator;
    }

    @GetMapping("/count/{variant}/{threads}")
    public CalculationResponse countPrimeNumbers(@PathVariable("variant") String variant, @PathVariable(value = "threads", required = false) Integer howManyThreads, @RequestParam BigInteger howMany) {
        BigInteger countedPrimes = switch(variant) {
            case "slow" -> howManyThreads > 1 ? naivePrimeNumberCalculator.countPrimes(howMany, howManyThreads) : naivePrimeNumberCalculator.countPrimes(howMany); // 18028ms for 540934
            case "medium" -> howManyThreads > 1 ? slightlyOptimizedPrimeNumberCalculator.countPrimes(howMany, howManyThreads) : slightlyOptimizedPrimeNumberCalculator.countPrimes(howMany);
            case "most" -> mostOptimizedPrimeNumberCalculator.countPrimes(howMany);
            default -> throw new InvalidParameterException(variant);
        };

        return new CalculationResponse(new BigDecimal(countedPrimes));
    }
}
