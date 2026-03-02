package dev.norrapat.testproject.calculator;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class Calculator {

    @Cacheable(value = "additions", key = "#a + ':' + #b")
    public int integerAddition(int a, int b) {
        return a + b;
    }

    @Cacheable(value = "subtractions", key = "#minuend + ':' + #subtrahend")
    public int integerSubtraction(int minuend, int subtrahend) {
        return minuend - subtrahend;
    }

    @Cacheable(value = "multiplications", key = "#a + ':' + #b")
    public int integerMultiplication(int a, int b) {
        return a * b;
    }

    @Cacheable(value = "divisions", key = "#dividend + ':' + #divisor")
    public int integerDivision(int dividend, int divisor) {
        return dividend / divisor;
    }
}
