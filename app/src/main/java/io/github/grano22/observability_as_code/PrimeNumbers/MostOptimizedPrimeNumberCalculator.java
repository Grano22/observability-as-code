package io.github.grano22.observability_as_code.PrimeNumbers;

import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

@Service
public class MostOptimizedPrimeNumberCalculator implements PrimeNumberCalculator {
    @Override
    public BigInteger countPrimes(BigInteger limit) {
        BigInteger sqrtLimitBI = bigIntSqRootCeil(limit);
        int sqrtLimit = sqrtLimitBI.intValue();

        ArrayList<Integer> smallPrimes = computeSmallPrimeNumbers(sqrtLimit);

        BigInteger segmentSize = BigInteger.valueOf(100);
        BigInteger low = BigInteger.valueOf(2);
        BigInteger count = BigInteger.ZERO;

        for (BigInteger segmentStart = low;
             segmentStart.compareTo(limit) < 0;
             segmentStart = segmentStart.add(segmentSize)) {

            BigInteger segmentEnd = segmentStart.add(segmentSize);
            if (segmentEnd.compareTo(limit) > 0) segmentEnd = limit;

            int size = segmentEnd.subtract(segmentStart).intValue();
            BitSet sieve = new BitSet(size);
            sieve.set(0, size);

            for (int p : smallPrimes) {
                BigInteger pBI = BigInteger.valueOf(p);
                BigInteger mod = segmentStart.mod(pBI);
                BigInteger start = mod.equals(BigInteger.ZERO) ? segmentStart : segmentStart.add(pBI.subtract(mod));

                for (BigInteger j = start;
                     j.compareTo(segmentEnd) < 0;
                     j = j.add(pBI)) {
                    int idx = j.subtract(segmentStart).intValue();
                    sieve.clear(idx);
                }
            }

            for (int i = 0; i < size; i++) {
                if (sieve.get(i)) {
                    count = count.add(BigInteger.ONE);
                }
            }
        }

        return count;
    }

    public ArrayList<Integer> computeSmallPrimeNumbers(int limit) {
        boolean[] isPrime = new boolean[limit + 1];

        for (int i = 2; i <= limit; i++) isPrime[i] = true;
        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        ArrayList<Integer> smallPrimes = new ArrayList<>();
        for (int i = 2; i <= limit; i++) {
            if (isPrime[i]) smallPrimes.add(i);
        }

        return smallPrimes;
    }

    @Override
    public boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }

        return true;
    }

    public static BigInteger bigIntSqRootCeil(BigInteger x) {
        BigInteger right = x, left = BigInteger.ZERO, mid;
        while (left.compareTo(right) < 0) {
            mid = left.add(right).add(BigInteger.ONE).shiftRight(1);
            if (mid.multiply(mid).compareTo(x) >= 0) right = mid.subtract(BigInteger.ONE);
            else left = mid;
        }
        if (left.multiply(left).compareTo(x) < 0) left = left.add(BigInteger.ONE);
        return left;
    }
}
