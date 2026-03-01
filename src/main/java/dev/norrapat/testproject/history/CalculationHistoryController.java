package dev.norrapat.testproject.history;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class CalculationHistoryController {

    private final CalculationHistoryService historyService;

    public CalculationHistoryController(CalculationHistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping
    public ResponseEntity<List<CalculationHistory>> getHistory(
            @RequestParam(required = false) String operation) {
        List<CalculationHistory> history = (operation != null)
                ? historyService.findByOperation(operation)
                : historyService.findAll();
        return ResponseEntity.ok(history);
    }
}
