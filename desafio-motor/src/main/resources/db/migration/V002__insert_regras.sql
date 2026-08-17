INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(1, 'PIX_VALOR_DE_0.01_ATE_300.00', 'PIX', 1, 0, 0.01, 300.00, 0, 0, 'SOMAR', 300, '2026-08-01 17:38:28.778918', '2026-08-01 17:38:28.778918');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(2, 'PIX_VALOR_DE_301_ATE_500', 'PIX', 1, 0, 301.00, 500.00, 0, 0, 'SOMAR', 400, '2026-08-01 17:39:00.683647', '2026-08-01 17:39:00.683647');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(3, 'PIX_VALOR_DE_5000.01_ATE_20000', 'PIX', 1, 0, 5000.01, 20000.00, 0, 0, 'SOMAR', 430, '2026-08-01 17:40:06.192166', '2026-08-01 17:40:06.192166');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(4, 'PIX_VALOR_ACIMA_20001', 'PIX', 1, 0, 20001.00, 0.00, 0, 0, 'SOMAR', 700, '2026-08-01 17:41:14.482729', '2026-08-01 17:41:14.482729');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(5, 'PIX_LISTA_PERMISSIVA', 'PIX', 1, 0, 0.00, 0.00, 1, 0, 'SUBTRAIR', 100, '2026-08-01 17:42:49.892821', '2026-08-01 17:42:49.892821');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(6, 'PIX_LISTA_RESTRITIVA', 'PIX', 1, 0, 0.00, 0.00, 0, 1, 'SOMAR', 200, '2026-08-01 17:43:38.136923', '2026-08-01 17:43:38.136923');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(7, 'CARTAO_VALOR_DE_0.01_ATE_300', 'CARTAO', 1, 0, 0.01, 300.00, 0, 0, 'SOMAR', 350, '2026-08-01 17:47:23.320321', '2026-08-01 17:47:23.320321');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(8, 'CARTAO_LISTA_PERMISSIVA', 'CARTAO', 1, 0, 0.00, 0.00, 1, 0, 'SUBTRAIR', 400, '2026-08-01 17:48:34.037717', '2026-08-01 17:48:34.037717');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(9, 'TED_VALOR_DE_0.01_ATE_300', 'TED', 1, 0, 0.01, 300.00, 0, 0, 'SOMAR', 280, '2026-08-01 17:49:40.763028', '2026-08-01 17:49:40.763028');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(10, 'TED_VALOR_ACIMA_20000.01', 'TED', 1, 0, 20000.01, 0.00, 0, 0, 'SOMAR', 750, '2026-08-01 17:50:39.242305', '2026-08-01 17:50:39.242305');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(11, 'TODOS_VALOR_DE_0.01_ATE_300', 'TODOS', 1, 0, 0.01, 300.00, 0, 0, 'SOMAR', 200, '2026-08-01 17:52:01.590233', '2026-08-01 17:52:01.590233');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(12, 'TODOS_VALOR_DE_301_ATE_5000', 'TODOS', 1, 0, 301.00, 5000.00, 0, 0, 'SOMAR', 300, '2026-08-01 17:52:50.318469', '2026-08-01 17:52:50.318469');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(13, 'TODOS_VALOR_DE_5001_ATE_20000', 'TODOS', 1, 0, 5001.00, 20000.00, 0, 0, 'SOMAR', 400, '2026-08-01 17:53:41.149946', '2026-08-01 17:53:41.149946');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(14, 'TODOS_VALOR_ACIMA_20000.01', 'TODOS', 1, 0, 20000.01, 0.00, 0, 0, 'SOMAR', 500, '2026-08-01 17:54:50.430860', '2026-08-01 17:54:50.430860');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(15, 'TODOS_LISTA_PERMISSIVA', 'TODOS', 1, 0, 0.00, 0.00, 1, 0, 'SUBTRAIR', 200, '2026-08-01 17:57:17.809093', '2026-08-01 17:57:17.809093');
INSERT INTO desafiomotordb.tb_regras
(regra_id, codigo, tipo_transacao, ativo, excluido, valor_minimo, valor_maximo, em_lista_permissiva, em_lista_restritiva, acao_tipo, acao_valor, data_criacao, data_alteracao)
VALUES(16, 'TODOS_LISTA_RESTRITIVA', 'TODOS', 1, 0, 0.00, 0.00, 0, 1, 'SOMAR', 400, '2026-08-01 17:58:32.894185', '2026-08-01 17:58:32.894185');