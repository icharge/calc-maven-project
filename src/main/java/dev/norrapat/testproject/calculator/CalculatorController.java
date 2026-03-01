package dev.norrapat.testproject.calculator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final Calculator calculator = new Calculator();

    @GetMapping("/divide")
    public ResponseEntity<Integer> divide(@RequestParam int dividend, @RequestParam int divisor) {
        return ResponseEntity.ok(calculator.integerDivision(dividend, divisor));
    }

    @GetMapping("/subtract")
    public ResponseEntity<Integer> subtract(@RequestParam int minuend, @RequestParam int subtrahend) {
        return ResponseEntity.ok(calculator.integerSubtraction(minuend, subtrahend));
    }
}
