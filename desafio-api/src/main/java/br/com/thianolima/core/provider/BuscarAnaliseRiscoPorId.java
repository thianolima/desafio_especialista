package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.AnaliseRisco;

import java.util.Optional;
import java.util.UUID;

public interface BuscarAnaliseRiscoPorId {

    Optional<AnaliseRisco> executar(UUID analiseId);
}
