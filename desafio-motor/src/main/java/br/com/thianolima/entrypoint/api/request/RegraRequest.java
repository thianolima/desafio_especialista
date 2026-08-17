package br.com.thianolima.entrypoint.api.request;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RegraRequest {

    @NotNull
    TipoTransacaoEnum tipoTransacao;

    @NotNull
    CondicaoRequest condicao;

    @NotNull
    AcaoRequest acao;

    Boolean ativo = true;

    public Regra toModel() {
        return new Regra(
                this.tipoTransacao,
                this.condicao.toModel(),
                this.acao.toModel()
        );
    }
}
