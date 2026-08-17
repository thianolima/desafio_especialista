package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.exception.RegraNaoEncontradaException;
import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegraPorCondicao;
import br.com.thianolima.core.provider.BuscarRegraPorId;
import br.com.thianolima.core.provider.BuscarRegrasPorFaixaValores;
import br.com.thianolima.core.provider.SalvarRegra;

public class AlterarRegraUseCase {

    private final SalvarRegra salvarRegra;
    private final BuscarRegraPorCondicao buscarRegraPorCondicao;
    private final BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores;
    private final BuscarRegraPorId buscarRegraPorId;

    public AlterarRegraUseCase(
            SalvarRegra salvarRegra,
            BuscarRegraPorCondicao buscarRegraPorCondicao,
            BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores,
            BuscarRegraPorId buscarRegraPorId
    ) {
        this.salvarRegra = salvarRegra;
        this.buscarRegraPorCondicao = buscarRegraPorCondicao;
        this.buscarRegrasPorFaixaValores = buscarRegrasPorFaixaValores;
        this.buscarRegraPorId = buscarRegraPorId;
    }

    public Regra executar(Regra novaRegra) {
        existeRegraCadastrada(novaRegra);
        validarDuplicidadeExata(novaRegra);
        validarConflitoDeFaixa(novaRegra);
        return salvarRegra.executar(novaRegra);
    }

    private void existeRegraCadastrada(Regra novaRegra){
        buscarRegraPorId.executar(novaRegra.getId())
                .orElseThrow(() -> new RegraNaoEncontradaException(
                        String.format("Não existe uma regra cadastrada com o ID: '%s'", novaRegra.getId())
                ));
    }

    private void validarDuplicidadeExata(Regra novaRegra) {
        buscarRegraPorCondicao.executar(novaRegra).stream()
                .filter(regraSalva -> !regraSalva.getId().equals(novaRegra.getId())).findFirst()
                .ifPresent(regraExistente -> {
                    throw new RegraDuplicadaException(
                            String.format("Já existe uma regra cadastrada com essas mesmas condições: '%s'", regraExistente.getCodigo())
                    );
                });
    }

    private void validarConflitoDeFaixa(Regra novaRegra) {
        if (!novaRegra.getCondicao().existeFaixaValor()) {
            return;
        }

        buscarRegrasPorFaixaValores.executar(
                novaRegra.getCondicao().getValorMinimo(),
                novaRegra.getCondicao().getValorMaximo(),
                novaRegra.getTipoTransacao()
        ).stream().filter(regraSalva -> !regraSalva.getId().equals(novaRegra.getId())).findFirst()
        .ifPresent(regraExistente -> {
            throw new RegraDuplicadaException(
                    String.format("A faixa de valor informada colide com a regra já cadastrada: '%s'", regraExistente.getCodigo())
            );
        });
    }
}

