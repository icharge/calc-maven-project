package dev.norrapat.testproject.calculator;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class Calculator {

    @Cacheable(value = "divisions", key = "#dividend + ':' + #divisor")
    public int integerDivision(int dividend, int divisor) {
        return dividend / divisor;
    }

    @Cacheable(value = "subtractions", key = "#minuend + ':' + #subtrahend")
    public int integerSubtraction(int minuend, int subtrahend) {
        return minuend - subtrahend;
    }
}
