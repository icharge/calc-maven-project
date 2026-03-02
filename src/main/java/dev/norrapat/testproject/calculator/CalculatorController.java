package dev.norrapat.testproject.calculator;

import dev.norrapat.testproject.history.CalculationHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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

    @PostMapping("/add")
    public ResponseEntity<Integer> add(@RequestBody CalculationRequest request) {
        int result = calculator.integerAddition(request.a(), request.b());
        historyService.save("add", request.a(), request.b(), result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/subtract")
    public ResponseEntity<Integer> subtract(@RequestBody CalculationRequest request) {
        int result = calculator.integerSubtraction(request.a(), request.b());
        historyService.save("subtract", request.a(), request.b(), result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/multiply")
    public ResponseEntity<Integer> multiply(@RequestBody CalculationRequest request) {
        int result = calculator.integerMultiplication(request.a(), request.b());
        historyService.save("multiply", request.a(), request.b(), result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/divide")
    public ResponseEntity<Integer> divide(@RequestBody CalculationRequest request) {
        int result = calculator.integerDivision(request.a(), request.b());
        historyService.save("divide", request.a(), request.b(), result);
        return ResponseEntity.ok(result);
    }
}
