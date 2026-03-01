package dev.norrapat.testproject.history;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CalculationHistoryService {

    private final CalculationHistoryRepository repository;

    public CalculationHistoryService(CalculationHistoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CalculationHistory save(String operation, int operandA, int operandB, int result) {
        return repository.save(new CalculationHistory(operation, operandA, operandB, result));
    }

    @Transactional(readOnly = true)
    public List<CalculationHistory> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<CalculationHistory> findByOperation(String operation) {
        return repository.findByOperation(operation);
    }
}
