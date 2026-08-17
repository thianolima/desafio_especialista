package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegras;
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
public class BuscarRegrasImpl implements BuscarRegras {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public List<Regra> executar() {
        log.info(
                "Listando todas as regras"
        );

        var consulta = """
                            SELECT r FROM RegraEntity r
                            WHERE r.excluido = false
                       """;

        return entityManager.createQuery(consulta, RegraEntity.class)
                .getResultList()
                .stream()
                .map(RegraEntity::toModel)
                .toList();
    }
}
