package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegraPorCondicao;
import br.com.thianolima.core.provider.BuscarRegrasPorFaixaValores;
import br.com.thianolima.core.provider.SalvarRegra;

public class InserirRegraUseCase {

    private final SalvarRegra salvarRegra;
    private final BuscarRegraPorCondicao buscarRegraPorCondicao;
    private final BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores;


    public InserirRegraUseCase(
            SalvarRegra salvarRegra,
            BuscarRegraPorCondicao buscarRegraPorCondicao,
            BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores
    ) {
        this.salvarRegra = salvarRegra;
        this.buscarRegraPorCondicao = buscarRegraPorCondicao;
        this.buscarRegrasPorFaixaValores = buscarRegrasPorFaixaValores;
    }

    public Regra executar(Regra novaRegra){
        validarDuplicidadeExata(novaRegra);
        validarConflitoDeFaixa(novaRegra);
        return salvarRegra.executar(novaRegra);
    }

    private void validarDuplicidadeExata(Regra novaRegra) {
        buscarRegraPorCondicao.executar(novaRegra)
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

        var regrasConflitantes = buscarRegrasPorFaixaValores.executar(
                novaRegra.getCondicao().getValorMinimo(),
                novaRegra.getCondicao().getValorMaximo(),
                novaRegra.getTipoTransacao()
        );

        if (!regrasConflitantes.isEmpty()) {
            throw new RegraDuplicadaException("A faixa de valor informada colide com regras já cadastradas.");
        }
    }
}
