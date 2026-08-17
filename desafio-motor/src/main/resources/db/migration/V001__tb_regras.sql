CREATE TABLE tb_regras (
   -- Chave Primária Técnica
   regra_id BIGINT AUTO_INCREMENT NOT NULL,

   -- Identificador de Negócio (ex: "pix_valor_ate_300")
   codigo VARCHAR(100) NOT NULL,

   tipo_transacao VARCHAR(30) NOT NULL,
   ativo BOOLEAN NOT NULL DEFAULT TRUE,
   excluido BOOLEAN NOT NULL DEFAULT FALSE,

   -- Condições (Intervalos)
   valor_minimo DECIMAL(15,2) NOT NULL DEFAULT 0.00,
   valor_maximo DECIMAL(15,2) NOT NULL DEFAULT 0.00,

   -- Condições (Listas)
   em_lista_permissiva BOOLEAN NOT NULL DEFAULT FALSE,
   em_lista_restritiva BOOLEAN NOT NULL DEFAULT FALSE,

   -- Ação (Pontuação)
   acao_tipo VARCHAR(20) NOT NULL,
   acao_valor INT NOT NULL,

   -- Auditoria (AuditingEntityListener do JPA)
   data_criacao DATETIME(6) NOT NULL,
   data_alteracao DATETIME(6) NOT NULL,

   PRIMARY KEY (regra_id),

   -- Constraints de validação de domínio
   CONSTRAINT ck_acao_tipo CHECK (acao_tipo IN ('SOMAR', 'SUBTRAIR')),
   CONSTRAINT ck_tipo_transacao CHECK (tipo_transacao IN ('PIX', 'CARTAO', 'TED', 'TODOS', 'DEFAULT'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Índice para a busca rápida do Motor de Decisão
CREATE INDEX idx_regras_tipo_ativo ON tb_regras (tipo_transacao, ativo, excluido);
