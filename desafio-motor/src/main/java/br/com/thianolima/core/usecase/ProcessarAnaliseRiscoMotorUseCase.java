package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarRegrasComTiposTransacao;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoMotor;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class ProcessarAnaliseRiscoMotorUseCase {

    private final BuscarRegrasComTiposTransacao buscarRegrasComTiposTransacao;
    private final ProduzirRetornoAnaliseRiscoMotor produzirRetornoAnaliseRiscoMotor;

    public ProcessarAnaliseRiscoMotorUseCase(
            BuscarRegrasComTiposTransacao buscarRegrasComTiposTransacao,
            ProduzirRetornoAnaliseRiscoMotor produzirRetornoAnaliseRiscoMotor
    ) {
        this.buscarRegrasComTiposTransacao = buscarRegrasComTiposTransacao;
        this.produzirRetornoAnaliseRiscoMotor = produzirRetornoAnaliseRiscoMotor;
    }

    public void executar(
            UUID analiseId,
            TipoTransacaoEnum tipoTransacao,
            BigDecimal valorTransacao,
            Boolean emListaPermissivel,
            Boolean emListaRestritiva
    ){
        var regras = buscarRegras(tipoTransacao);
        var pontos = calcularPontuacao(
                regras,
                valorTransacao,
                emListaPermissivel,
                emListaRestritiva
        );
        var risco = classificarRisco(pontos);

        produzirRetornoAnaliseRiscoMotor.executar(
                analiseId,
                pontos,
                risco
        );
    }

    private Integer calcularPontosPorListaPermissivel(
            List<Regra> regras
    ){
        return regras.stream()
                .filter(regra ->
                        regra.getCondicao().existeListaPermissiva()
                )
                .mapToInt(regra -> regra.getAcao().getValorParaScore())
                .sum();
    }

    private Integer calcularPontosPorListaRestritiva(
            List<Regra> regras
    ){
        return regras.stream()
                .filter(regra ->
                        regra.getCondicao().existeListaRestritiva()
                )
                .mapToInt(regra -> regra.getAcao().getValorParaScore())
                .sum();
    }

    private Integer calularPontosPorFaixaValor(
            List<Regra> regras,
            BigDecimal valorTransacao
    ){
        return regras.stream()
                .filter(regra ->
                        regra.getCondicao().existeFaixaValor() &&
                        regra.getCondicao().atendeFaixaValor(valorTransacao)
                )
                .mapToInt(regra -> regra.getAcao().getValorParaScore())
                .sum();
    }

    private List<Regra> buscarRegras(TipoTransacaoEnum tipoTransacao){
        return buscarRegrasComTiposTransacao.executar(
                List.of(
                        tipoTransacao,
                        TipoTransacaoEnum.TODOS
                )
        );
    }

    private Integer calcularPontuacao(
            List<Regra> regras,
            BigDecimal valorTransacao,
            Boolean emListaPermissivel,
            Boolean emListaRestritiva
    ){
        Integer pontos = calularPontosPorFaixaValor(regras, valorTransacao);;

        if(emListaPermissivel){
            pontos += calcularPontosPorListaPermissivel(regras);
        }

        if(emListaRestritiva) {
            pontos += calcularPontosPorListaRestritiva(regras);
        }

        return (pontos <= 0) ? 0 : pontos;
    }

    private ClassificaoRiscoEnum classificarRisco(Integer score){
        return Arrays.stream(ClassificaoRiscoEnum.values())
                .filter(risco -> risco.pertence(score))
                .findFirst()
                .orElseThrow();
    }
}
