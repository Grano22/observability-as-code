package io.github.grano22.observability_as_code.PrimeNumbers;

import java.math.BigInteger;

public interface PrimeNumberCalculator {
    BigInteger countPrimes(BigInteger limit);
    public boolean isPrime(int n);
}
