package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.Condicao;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Embeddable
public class CondicaoEntity {
    @Column(name = "valor_minimo", precision = 15, scale = 2)
    private BigDecimal valorMinimo;

    @Column(name = "valor_maximo", precision = 15, scale = 2)
    private BigDecimal valorMaximo;

    @Column(name = "em_lista_permissiva")
    private Boolean emListaPermissiva;

    @Column(name = "em_lista_restritiva")
    private Boolean emListaRestritiva;

    public Condicao toModel(){
        return new Condicao(
                this.valorMinimo,
                this.valorMaximo,
                emListaPermissiva,
                emListaRestritiva
        );
    }
}
