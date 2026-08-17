package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegraPorId;
import br.com.thianolima.infrastructure.database.entity.RegraEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarRegraPorIdImpl implements BuscarRegraPorId {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public Optional<Regra> executar(Long id) {
        log.info(
                "Pesquisando regra por Id. id={}",
                id
        );

        var consulta = """
                          SELECT r FROM RegraEntity r
                          WHERE r.id = :id
                          AND r.excluido = false
                       """;

        return entityManager.createQuery(consulta, RegraEntity.class)
                .setParameter("id", id)
                .getResultList()
                .stream()
                .findFirst()
                .map(RegraEntity::toModel);
    }
}
