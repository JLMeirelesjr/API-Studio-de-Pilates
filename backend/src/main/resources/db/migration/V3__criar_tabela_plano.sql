CREATE TABLE plano (
    id               BIGSERIAL      PRIMARY KEY,
    nome             VARCHAR(100)   NOT NULL,
    atividade_id     BIGINT         NOT NULL REFERENCES atividade (id),
    aulas_por_semana SMALLINT       NOT NULL,
    duracao_meses    SMALLINT       NOT NULL DEFAULT 1,
    valor_mensal     DECIMAL(10, 2) NOT NULL,
    ativo            BOOLEAN        NOT NULL DEFAULT TRUE,

    CONSTRAINT ck_plano_aulas_por_semana CHECK (aulas_por_semana > 0),
    CONSTRAINT ck_plano_duracao_meses    CHECK (duracao_meses IN (1, 3, 6, 12)),
    CONSTRAINT ck_plano_valor_mensal     CHECK (valor_mensal >= 0),
    CONSTRAINT uq_plano_combinacao       UNIQUE (atividade_id, aulas_por_semana, duracao_meses)
);

CREATE INDEX idx_plano_atividade ON plano (atividade_id);