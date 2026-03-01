-- Sequence for calculation_history primary key
CREATE SEQUENCE calc_history_seq START WITH 1 INCREMENT BY 1;

-- Calculation history table
CREATE TABLE calculation_history (
    id            NUMBER(19)    DEFAULT calc_history_seq.NEXTVAL PRIMARY KEY,
    operation     VARCHAR2(20)  NOT NULL,
    operand_a     NUMBER(10)    NOT NULL,
    operand_b     NUMBER(10)    NOT NULL,
    result        NUMBER(10)    NOT NULL,
    calculated_at TIMESTAMP     NOT NULL
);

CREATE INDEX idx_calc_history_operation ON calculation_history (operation);
