package br.com.thianolima.entrypoint.api.request;

import br.com.thianolima.core.model.Condicao;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CondicaoRequest {
    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    public Condicao toModel(){
        return new Condicao(
                this.valorMinimo,
                this.valorMaximo,
                this.emListaPermissiva,
                this.emListaRestritiva
        );
    }
}
