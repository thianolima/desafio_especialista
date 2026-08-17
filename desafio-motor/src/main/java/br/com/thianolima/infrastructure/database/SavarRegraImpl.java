package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.SalvarRegra;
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
public class SavarRegraImpl implements SalvarRegra {

    @PersistenceContext
    private final EntityManager entityManager;

    @Transactional
    @Override
    public Regra executar(Regra regra) {
        var novaRegra = new RegraEntity(regra);
        var regraSalva = entityManager.merge(novaRegra);

        log.info(
                "Regra salva. id={}",
                novaRegra.getId()
        );

        return regraSalva.toModel();
    }
}
