package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.Condicao;
import br.com.thianolima.entrypoint.api.request.CondicaoRequest;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CondicaoResponse extends CondicaoRequest {
    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    public CondicaoResponse(Condicao condicao) {
        this.valorMinimo = condicao.getValorMinimo();
        this.valorMaximo = condicao.getValorMinimo();
        this.emListaPermissiva = condicao.getEmListaPermissiva();
        this.emListaRestritiva = condicao.getEmListaRestritiva();
    }
}
