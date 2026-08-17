package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.ListaPermissivaRestritiva;
import br.com.thianolima.core.model.TipoListaEnum;
import br.com.thianolima.core.provider.BuscarListaPermissivaRestritiva;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoLista;

import java.util.List;
import java.util.UUID;

public class ProcessarAnaliseRiscoListaUseCase {

    private final BuscarListaPermissivaRestritiva buscarListaPermissivaRestritiva;
    private final ProduzirRetornoAnaliseRiscoLista produzirRetornoAnaliseRiscoLista;

    public ProcessarAnaliseRiscoListaUseCase(
            BuscarListaPermissivaRestritiva buscarListaPermissivaRestritiva,
            ProduzirRetornoAnaliseRiscoLista produzirRetornoAnaliseRiscoLista
    ) {
        this.buscarListaPermissivaRestritiva = buscarListaPermissivaRestritiva;
        this.produzirRetornoAnaliseRiscoLista = produzirRetornoAnaliseRiscoLista;
    }

    public void executar(
            UUID analiseId,
            String cpf,
            String ip,
            UUID deviceId
    ) {
        List<ListaPermissivaRestritiva> resultado = buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId);

        var emListaPermissiva = !resultado.stream()
                .filter(item -> item.getTipoLista().equals(TipoListaEnum.PERMISSIVA))
                .toList().isEmpty();

        var emListaRestritiva = !resultado.stream()
                .filter(item -> item.getTipoLista().equals(TipoListaEnum.RESTRITIVA))
                .toList().isEmpty();

        produzirRetornoAnaliseRiscoLista.executar(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );
    }

}
