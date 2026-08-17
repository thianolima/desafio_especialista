package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarRegrasComTiposTransacao;
import br.com.thianolima.infrastructure.database.entity.RegraEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarRegrasComTiposTransacaoImpl implements BuscarRegrasComTiposTransacao {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public List<Regra> executar(List<TipoTransacaoEnum> tiposTransacao) {
        log.info(
                "Pesquisando regra contendo o tipo de trasacao. Tipos de Transacao={}",
                tiposTransacao
        );

        var consulta = """
                            SELECT r FROM RegraEntity r
                            WHERE r.excluido = false
                            AND r.ativo = true
                            AND r.tipoTransacao in :tipoTransacao
                       """;

        return entityManager.createQuery(consulta, RegraEntity.class)
                .setParameter("tipoTransacao", tiposTransacao)
                .getResultList()
                .stream()
                .map(RegraEntity::toModel)
                .toList();    }
}
