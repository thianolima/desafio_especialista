package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoLista;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;

public class IniciarAnaliseRiscoUseCase {

    private final SalvarAnaliseRisco salvarAnaliseRisco;
    private final ProduzirComandoAnaliseRiscoLista produzirComandoAnaliseRiscoLista;

    public IniciarAnaliseRiscoUseCase(
            SalvarAnaliseRisco salvarAnaliseRisco,
            ProduzirComandoAnaliseRiscoLista produzirComandoAnaliseRiscoLista
    ) {
        this.salvarAnaliseRisco = salvarAnaliseRisco;
        this.produzirComandoAnaliseRiscoLista = produzirComandoAnaliseRiscoLista;
    }

    public AnaliseRisco executar(AnaliseRisco analiseRisco){
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.RECEBIDA);
        salvarAnaliseRisco.executar(analiseRisco);
        produzirComandoAnaliseRiscoLista.executar(analiseRisco);
        return analiseRisco;
    }
}
