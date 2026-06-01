CREATE TABLE users (
                       id UUID PRIMARY KEY,
                       created_at TIMESTAMP NOT NULL,

                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL
);

CREATE TABLE accounts (
                          id UUID PRIMARY KEY,
                          created_at TIMESTAMP NOT NULL,

                          balance NUMERIC(19,2) NOT NULL DEFAULT 0,
                          active BOOLEAN NOT NULL DEFAULT TRUE,

                          pix_key VARCHAR(255),
                          pix_key_type VARCHAR(30),

                          user_id UUID NOT NULL,

                          CONSTRAINT fk_account_user
                              FOREIGN KEY (user_id)
                                  REFERENCES users(id)
);

CREATE TABLE transactions (
                              id UUID PRIMARY KEY,
                              created_at TIMESTAMP NOT NULL,

                              sender_account_id UUID NOT NULL,
                              receiver_account_id UUID NOT NULL,

                              amount NUMERIC(19,2) NOT NULL,

                              status VARCHAR(20) NOT NULL,
                              type VARCHAR(30) NOT NULL,

                              authorization_id VARCHAR(100),

                              CONSTRAINT fk_transaction_sender
                                  FOREIGN KEY (sender_account_id)
                                      REFERENCES accounts(id),

                              CONSTRAINT fk_transaction_receiver
                                  FOREIGN KEY (receiver_account_id)
                                      REFERENCES accounts(id)
);

CREATE UNIQUE INDEX idx_users_email
    ON users(email);

CREATE UNIQUE INDEX idx_accounts_pix_key
    ON accounts(pix_key);

CREATE INDEX idx_accounts_user_id
    ON accounts(user_id);

CREATE INDEX idx_transactions_sender
    ON transactions(sender_account_id);

CREATE INDEX idx_transactions_receiver
    ON transactions(receiver_account_id);

CREATE INDEX idx_transactions_created_at
    ON transactions(created_at);