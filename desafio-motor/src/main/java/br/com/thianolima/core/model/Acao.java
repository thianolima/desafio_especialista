package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.Optional;

@Getter
@Setter
public class Acao {
    Integer valor;
    TipoAcaoEnum tipo;

    public Acao(
            Integer valor,
            TipoAcaoEnum tipo
    ) {
        this.valor = valor;
        this.tipo = tipo;
        validarCriacao();
    }

    private void validarCriacao(){
        Optional.ofNullable(this.tipo)
                .orElseThrow(() -> new RegraInvalidaException("O tipo de ação não pode ser nulo."));

        Optional.ofNullable(this.valor)
                .orElseThrow(() -> new RegraInvalidaException("O valor dos pontos não podem ser nulo."));

        if (this.valor <= 0) {
            throw new RegraInvalidaException("O valor dos pontos da ação deve ser maior que zero.");
        }
    }

    public Integer getValorParaScore(){
        return this.tipo.equals(TipoAcaoEnum.SUBTRAIR) ? -this.valor : this.valor;
    }
}
