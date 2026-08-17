package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.Regra;

import java.util.Optional;

public interface BuscarRegraPorId {

    Optional<Regra> executar(Long id);
}
