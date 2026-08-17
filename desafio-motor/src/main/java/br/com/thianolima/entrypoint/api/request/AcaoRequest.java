package br.com.thianolima.entrypoint.api.request;

import br.com.thianolima.core.model.Acao;
import br.com.thianolima.core.model.TipoAcaoEnum;
import lombok.Getter;

@Getter
public class AcaoRequest {
    Integer valor;
    TipoAcaoEnum tipo;

    public Acao toModel(){
        return new Acao(
                this.valor,
                this.tipo
        );
    }
}
