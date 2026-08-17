package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.Acao;
import br.com.thianolima.core.model.TipoAcaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Embeddable
public class AcaoEntity {
    @Enumerated(EnumType.STRING)
    @Column(name = "acao_tipo")
    TipoAcaoEnum tipo;

    @Column(name = "acao_valor")
    Integer valor;

    public Acao toModel(){
        return new Acao(
                this.valor,
                this.tipo
        );
    }
}

