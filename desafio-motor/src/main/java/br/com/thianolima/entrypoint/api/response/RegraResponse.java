package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.entrypoint.api.request.AcaoRequest;
import br.com.thianolima.entrypoint.api.request.CondicaoRequest;
import lombok.Getter;

@Getter
public class RegraResponse {
    Long id;
    String codigo;
    TipoTransacaoEnum tipoTransacao;
    CondicaoRequest condicao;
    AcaoRequest acao;
    Boolean ativo;

    public RegraResponse(Regra regra){
        this.id = regra.getId();
        this.codigo = regra.getCodigo();
        this.tipoTransacao = regra.getTipoTransacao();
        this.acao = new AcaoResponse(regra.getAcao());
        this.condicao = new CondicaoResponse(regra.getCondicao());
        this.ativo = regra.getAtivo();
    }
}
