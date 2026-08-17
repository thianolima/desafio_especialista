package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.Regra;

import java.util.Optional;

public interface BuscarRegraPorCondicao {
    Optional<Regra> executar(Regra regra);
}