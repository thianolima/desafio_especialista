package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.provider.ExcluirRegra;
import br.com.thianolima.infrastructure.database.entity.RegraEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExcluirRegraImpl implements ExcluirRegra {
    @PersistenceContext
    private final EntityManager entityManager;

    @Transactional
    @Override
    public void executar(Long regraId) {
        log.info(
                "Excluindo Regra. id={}",
                regraId
        );

        var regra = entityManager.find(RegraEntity.class, regraId);
        regra.setExcluido(true);
        entityManager.merge(regra);
    }
}
