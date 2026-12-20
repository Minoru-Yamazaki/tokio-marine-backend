CREATE TABLE transfer_fee_ranges (
    id           BIGINT        NOT NULL AUTO_INCREMENT,
    minimum_days INTEGER       NOT NULL,
    maximum_days INTEGER       NOT NULL,
    fixed_fee    DECIMAL(19,2) NOT NULL,
    percentage   DECIMAL(7,6)  NOT NULL,
    CONSTRAINT pk_transfer_fee_ranges PRIMARY KEY (id),
    CONSTRAINT chk_minimum_days_non_negative CHECK (minimum_days >= 0),
    CONSTRAINT chk_maximum_days_gte_minimum  CHECK (maximum_days >= minimum_days),
    CONSTRAINT chk_fixed_fee_non_negative    CHECK (fixed_fee >= 0),
    CONSTRAINT chk_percentage_non_negative   CHECK (percentage >= 0)
);
