package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegraPorCondicao;
import br.com.thianolima.infrastructure.database.entity.RegraEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarRegraPorCondicaoImpl implements BuscarRegraPorCondicao {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public Optional<Regra> executar(Regra regra) {
        log.info(
                "Pesquisando regra por Condicao. tipoTransacao={}, emListaPermissiva={}, emListaRestritiva={}, valorMinimo={}, valorMaximo={}",
                regra.getTipoTransacao(),
                regra.getCondicao().getEmListaPermissiva(),
                regra.getCondicao().getEmListaRestritiva(),
                regra.getCondicao().getValorMinimo(),
                regra.getCondicao().getValorMaximo()
        );

        var consulta = """
                          SELECT r FROM RegraEntity r
                          WHERE r.ativo = true 
                          AND r.excluido = false
                          AND r.tipoTransacao = :tipoTransacao
                          AND r.condicao.emListaPermissiva = :emListaPermissiva
                          AND r.condicao.emListaRestritiva = :emListaRestritiva
                          AND r.condicao.valorMinimo = :valorMinimo
                          AND r.condicao.valorMaximo = :valorMaximo                          
                       """;

        List<RegraEntity> resultados = entityManager.createQuery(consulta, RegraEntity.class)
                .setParameter("tipoTransacao",regra.getTipoTransacao())
                .setParameter("emListaPermissiva", regra.getCondicao().getEmListaPermissiva())
                .setParameter("emListaRestritiva", regra.getCondicao().getEmListaRestritiva())
                .setParameter("valorMinimo", regra.getCondicao().getValorMinimo())
                .setParameter("valorMaximo", regra.getCondicao().getValorMaximo())
                .getResultList();

        return resultados.stream()
                .findFirst()
                .map(RegraEntity::toModel);
    }
}
