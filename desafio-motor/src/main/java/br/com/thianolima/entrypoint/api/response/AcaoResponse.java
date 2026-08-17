package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.Acao;
import br.com.thianolima.core.model.TipoAcaoEnum;
import br.com.thianolima.entrypoint.api.request.AcaoRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
public class AcaoResponse extends AcaoRequest {
    Integer valor;
    TipoAcaoEnum tipo;

    public AcaoResponse(Acao acao) {
        this.valor = acao.getValor();
        this.tipo = acao.getTipo();
    }
}
