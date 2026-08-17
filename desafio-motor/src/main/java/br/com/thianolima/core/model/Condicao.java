package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class Condicao {
    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    public Condicao(
            BigDecimal valorMinimo,
            BigDecimal valorMaximo,
            Boolean emListaPermissiva,
            Boolean emListaRestritiva
    ) {
        this.valorMinimo = valorMinimo != null ? valorMinimo : BigDecimal.ZERO;
        this.valorMaximo = valorMaximo != null ? valorMaximo : BigDecimal.ZERO;
        this.emListaPermissiva = Boolean.TRUE.equals(emListaPermissiva);
        this.emListaRestritiva = Boolean.TRUE.equals(emListaRestritiva);
        validarCriacao();
    }

    private void validarCriacao() {
        validarFaixaValor();

        if (!this.emListaPermissiva && !this.emListaRestritiva && !existeFaixaValor()) {
            throw new RegraInvalidaException("A condição deve possuir valores referentes a faixa de valor ou lista.");
        }

        if (quantidadeCondicoes() > 1) {
            throw new RegraInvalidaException("A regra deve possuir apenas uma condição por vez.");
        }
    }

    private void validarFaixaValor() {
        if (this.valorMinimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new RegraInvalidaException("O valor mínimo da transação não pode ser negativo.");
        }
        if (this.valorMaximo.compareTo(BigDecimal.ZERO) < 0) {
            throw new RegraInvalidaException("O valor máximo da transação não pode ser negativo.");
        }
        if (this.valorMaximo.compareTo(BigDecimal.ZERO) > 0 && this.valorMinimo.compareTo(this.valorMaximo) > 0) {
            throw new RegraInvalidaException("O valor mínimo (" + this.valorMinimo + ") não pode ser maior que o valor máximo (" + this.valorMaximo + ").");
        }
    }

    public boolean atendeFaixaValor(BigDecimal valorTransacao) {
        if (valorTransacao == null || !existeFaixaValor()) {
            return false;
        }

        boolean maiorIgualMinimo = valorTransacao.compareTo(this.valorMinimo) >= 0;
        boolean semTeto = this.valorMaximo.compareTo(BigDecimal.ZERO) == 0;
        boolean menorIgualMaximo = semTeto || valorTransacao.compareTo(this.valorMaximo) <= 0;

        return maiorIgualMinimo && menorIgualMaximo;
    }

    public boolean existeListaPermissiva() {
        return emListaPermissiva;
    }

    public boolean existeListaRestritiva() {
        return emListaRestritiva;
    }

    public boolean existeFaixaValor() {
        return this.valorMinimo.compareTo(BigDecimal.ZERO) > 0 && this.valorMaximo.compareTo(BigDecimal.ZERO) >= 0;
    }

    private int quantidadeCondicoes(){
        var quantidade = 0;
        if (existeFaixaValor()) quantidade++;
        if (emListaPermissiva) quantidade++;
        if (emListaRestritiva) quantidade++;
        return quantidade;
    }
}