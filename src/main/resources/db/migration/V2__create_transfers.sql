CREATE TABLE transfers (
    id                   VARCHAR(36)    NOT NULL,
    source_account       VARCHAR(10)    NOT NULL,
    destination_account  VARCHAR(10)    NOT NULL,
    amount               DECIMAL(19,2)  NOT NULL,
    fee                  DECIMAL(19,2)  NOT NULL,
    transfer_date        DATE           NOT NULL,
    scheduled_at         DATE           NOT NULL,
    CONSTRAINT pk_transfers PRIMARY KEY (id),
    CONSTRAINT chk_different_accounts CHECK (source_account <> destination_account),
    CONSTRAINT chk_amount_positive     CHECK (amount > 0),
    CONSTRAINT chk_fee_non_negative    CHECK (fee >= 0),
    CONSTRAINT chk_source_length       CHECK (LENGTH(source_account) = 10),
    CONSTRAINT chk_destination_length  CHECK (LENGTH(destination_account) = 10)
);
