CREATE DATABASE medfutura;

CREATE TABLE pessoas (
    id BIGSERIAL NOT NULL,
    apelido VARCHAR(32) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    nascimento DATE NOT NULL,
    CONSTRAINT pk_pessoas PRIMARY KEY (id)
);

CREATE UNIQUE INDEX uk_pessoas_apelido ON pessoas (LOWER(apelido));

CREATE TABLE pessoa_stack (
    pessoa_id BIGINT NOT NULL,
    stack VARCHAR(32) NOT NULL,
    CONSTRAINT fk_pessoa_stack_pessoa FOREIGN KEY (pessoa_id) REFERENCES pessoas(id) ON DELETE CASCADE
);

CREATE INDEX ix_pessoa_stack_pessoa_id ON pessoa_stack (pessoa_id);