package dev.norrapat.testproject.history;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "calculation_history")
public class CalculationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "calc_history_seq")
    @SequenceGenerator(name = "calc_history_seq", sequenceName = "calc_history_seq", allocationSize = 1)
    private Long id;

    @Column(nullable = false, length = 20)
    private String operation;

    @Column(name = "operand_a", nullable = false)
    private int operandA;

    @Column(name = "operand_b", nullable = false)
    private int operandB;

    @Column(nullable = false)
    private int result;

    @Column(name = "calculated_at", nullable = false)
    private LocalDateTime calculatedAt;

    protected CalculationHistory() {
    }

    public CalculationHistory(String operation, int operandA, int operandB, int result) {
        this.operation = operation;
        this.operandA = operandA;
        this.operandB = operandB;
        this.result = result;
        this.calculatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getOperation() {
        return operation;
    }

    public int getOperandA() {
        return operandA;
    }

    public int getOperandB() {
        return operandB;
    }

    public int getResult() {
        return result;
    }

    public LocalDateTime getCalculatedAt() {
        return calculatedAt;
    }
}
