package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.exception.RegraNaoEncontradaException;
import br.com.thianolima.core.provider.BuscarRegraPorId;
import br.com.thianolima.core.provider.ExcluirRegra;

public class ExcluirRegraUseCase {

    private final BuscarRegraPorId buscarRegraPorId;
    private final ExcluirRegra excluirRegra;

    public ExcluirRegraUseCase(
            BuscarRegraPorId buscarRegraPorId,
            ExcluirRegra excluirRegra
    ) {
        this.buscarRegraPorId = buscarRegraPorId;
        this.excluirRegra = excluirRegra;
    }


    public void executar(Long regraId){
        existeRegraCadastrada(regraId);
        excluirRegra.executar(regraId);
    }

    private void existeRegraCadastrada(Long regraId){
        buscarRegraPorId.executar(regraId)
                .orElseThrow(() -> new RegraNaoEncontradaException(
                        String.format("Não existe uma regra cadastrada com o ID: '%s'", regraId)
                ));
    }
}
