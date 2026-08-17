package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;

import java.util.UUID;

public class BuscarUltimaEtapaAnaliseRiscoUseCase {

    private final BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    public BuscarUltimaEtapaAnaliseRiscoUseCase(
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ) {
        this.buscarAnaliseRiscoPorId = buscarAnaliseRiscoPorId;
    }

    public AnaliseRisco executar(UUID analiseId){
        return buscarAnaliseRiscoPorId.executar(analiseId)
                .orElseThrow(() -> new AnaliseRiscoNaoEncontradaException("Análise de risco não encontrada"));
    }
}
