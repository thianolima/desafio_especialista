package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarRegrasPorFaixaValores;
import br.com.thianolima.infrastructure.database.entity.RegraEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarRegrasPorFaixaValoresImpl implements BuscarRegrasPorFaixaValores {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public List<Regra> executar(
            BigDecimal valorMinimo,
            BigDecimal valorMaximo,
            TipoTransacaoEnum tipoTransacao
    ) {
        log.info(
                "Pesquisando regra por faixa de valor e tipo de transacao. Valor Minimo={} Valor Maximo={} Tipo de Transacao={}",
                valorMinimo,
                valorMaximo,
                tipoTransacao
        );

        var consulta = """
                          SELECT r FROM RegraEntity r
                          WHERE r.ativo = true
                          AND r.excluido = false
                          AND r.tipoTransacao = :tipoTransacao
                          AND (r.condicao.valorMaximo = 0 OR :valorMinimo <= r.condicao.valorMaximo)
                          AND (:valorMaximo = 0 OR :valorMaximo >= r.condicao.valorMinimo)
                       """;

        return entityManager.createQuery(consulta, RegraEntity.class)
                .setParameter("tipoTransacao", tipoTransacao)
                .setParameter("valorMinimo", valorMinimo)
                .setParameter("valorMaximo", valorMaximo)
                .getResultList()
                .stream()
                .map(RegraEntity::toModel)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
