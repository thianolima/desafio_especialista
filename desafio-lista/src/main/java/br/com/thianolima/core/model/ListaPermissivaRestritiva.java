package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.ListaPermissivaRestritivaInvalidaException;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Getter
@Setter
public class ListaPermissivaRestritiva {
    private String id;
    private TipoListaEnum tipoLista;

    public ListaPermissivaRestritiva(
            String id,
            TipoListaEnum tipoLista
    ) {
        this.id = id;
        this.tipoLista = tipoLista;
        validarCriacao();
    }

    private void validarCriacao(){
        Optional.ofNullable(this.id)
                .orElseThrow(() -> new ListaPermissivaRestritivaInvalidaException("O tipo de transação não pode ser nulo."));

        Optional.ofNullable(this.tipoLista)
                .orElseThrow(() -> new ListaPermissivaRestritivaInvalidaException("A condição da regra não podem ser nula."));
    }
}
