-- V1__create_users_table.sql

CREATE TABLE accounts (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          sku VARCHAR(100) NOT NULL,
                          principal VARCHAR(150) NOT NULL,
                          secret VARCHAR(255) NOT NULL,
                          email VARCHAR(150) NOT NULL,
                          locked BOOLEAN NOT NULL DEFAULT FALSE,
                          enabled BOOLEAN NOT NULL DEFAULT TRUE,
                          account_non_expired BOOLEAN NOT NULL DEFAULT TRUE,
                          credentials_non_expired BOOLEAN NOT NULL DEFAULT TRUE,
                          account_non_locked BOOLEAN NOT NULL DEFAULT TRUE,
                          verified BOOLEAN NOT NULL DEFAULT FALSE,
                          firstName VARCHAR(255),
                          lastName VARCHAR(255),
                          nickname VARCHAR(255) ,
                          midName VARCHAR(255),
                          PRIMARY KEY (id),

    -- Unique constraints
                          UNIQUE KEY uq_accounts_sku (sku),
                          UNIQUE KEY uq_accounts_principal (principal),
                          UNIQUE KEY uq_accounts_email (email)
);