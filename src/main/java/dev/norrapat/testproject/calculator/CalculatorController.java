package dev.norrapat.testproject.calculator;

import dev.norrapat.testproject.history.CalculationHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final Calculator calculator;
    private final CalculationHistoryService historyService;

    public CalculatorController(Calculator calculator, CalculationHistoryService historyService) {
        this.calculator = calculator;
        this.historyService = historyService;
    }

    @GetMapping("/divide")
    public ResponseEntity<Integer> divide(@RequestParam int dividend, @RequestParam int divisor) {
        int result = calculator.integerDivision(dividend, divisor);
        historyService.save("divide", dividend, divisor, result);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/subtract")
    public ResponseEntity<Integer> subtract(@RequestParam int minuend, @RequestParam int subtrahend) {
        int result = calculator.integerSubtraction(minuend, subtrahend);
        historyService.save("subtract", minuend, subtrahend, result);
        return ResponseEntity.ok(result);
    }
}
