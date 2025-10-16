package io.github.grano22.observability_as_code.PrimeNumbers;

import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class SlightlyOptimizedPrimeNumberCalculator implements PrimeNumberCalculator {
    @Override
    public BigInteger countPrimes(BigInteger limit) {
        BigInteger count = BigInteger.ZERO;
        for (int i = 2; BigInteger.valueOf(i).compareTo(limit) <= 0; i++) {
            if (isPrime(i)) count = count.add(BigInteger.ONE);
        }

        return count;
    }

    public BigInteger countPrimes(BigInteger limit, int threads) {
        BigInteger total = BigInteger.ZERO;
        try {
            ExecutorService exec = Executors.newFixedThreadPool(threads);
            List<Future<Integer>> results = new ArrayList<>();
            for (int i = 2; BigInteger.valueOf(i).compareTo(limit) <= 0; i++) {
                final int num = i;
                results.add(exec.submit(() -> isPrime(num) ? 1 : 0));
            }

            for (Future<Integer> f : results) total = total.add(BigInteger.valueOf(f.get()));

            exec.shutdown();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    @Override
    public boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }

        return true;
    }
}
