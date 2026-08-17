package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.provider.BuscarRegras;

import java.util.List;

public class ListarRegrasUseCase {

    private final BuscarRegras buscarRegras;

    public ListarRegrasUseCase(
            BuscarRegras buscarTodasRegras
    ) {
        this.buscarRegras = buscarTodasRegras;
    }

    public List<Regra> executar() {
        return buscarRegras.executar();
    }
}
