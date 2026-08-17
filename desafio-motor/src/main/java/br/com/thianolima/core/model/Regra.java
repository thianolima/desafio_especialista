package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Optional;

@Getter
@Setter
public class Regra {
    Long id;
    String codigo;
    TipoTransacaoEnum tipoTransacao;
    Condicao condicao;
    Acao acao;
    Boolean ativo;

    public Regra(
            Long id,
            String codigo,
            TipoTransacaoEnum tipoTransacao,
            Condicao condicao,
            Acao acao,
            Boolean ativo
    ) {
        this.id = id;
        this.tipoTransacao = tipoTransacao;
        this.condicao = condicao;
        this.acao = acao;
        this.ativo = ativo != null ? ativo : true;

        validarCriacao();

        this.codigo = codigo != null ? codigo : gerarCodigo();
    }

    public Regra(
            TipoTransacaoEnum tipoTransacao,
            Condicao condicao,
            Acao acao
    ) {
        this.tipoTransacao = tipoTransacao;
        this.condicao = condicao;
        this.acao = acao;
        this.ativo = true;
        this.codigo = gerarCodigo();
        validarCriacao();
    }

    private String gerarCodigo() {
        String descricao = this.tipoTransacao.name();
        if(condicao.existeFaixaValor()){
            if(condicao.getValorMaximo().compareTo(BigDecimal.ZERO) > 0)
                return descricao.concat("_VALOR_DE_" + condicao.getValorMinimo().toString() + "_ATE_" + condicao.getValorMaximo());
            else
                return descricao.concat("_VALOR_ACIMA_" + condicao.getValorMinimo().toString());
        }
        if(condicao.getEmListaPermissiva()){
            return descricao.concat("_LISTA_PERMISSIVA");
        }
        if(condicao.getEmListaRestritiva()){
            return descricao.concat("_LISTA_RESTRITIVA");
        }
        return descricao;
    }

    private void validarCriacao(){
        Optional.ofNullable(this.tipoTransacao)
                .orElseThrow(() -> new RegraInvalidaException("O tipo de transação não pode ser nulo."));

        Optional.ofNullable(this.condicao)
                .orElseThrow(() -> new RegraInvalidaException("A condição da regra não podem ser nula."));

        Optional.ofNullable(this.acao)
                .orElseThrow(() -> new RegraInvalidaException("A ação da regra não pode ser nula."));
    }
}
