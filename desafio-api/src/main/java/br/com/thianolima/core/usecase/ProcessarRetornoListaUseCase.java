package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoDuplicadaException;
import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoMotor;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Slf4j
public class ProcessarRetornoListaUseCase {

    private final ProduzirComandoAnaliseRiscoMotor produzirComandoAnaliseRiscoMotor;
    private final SalvarAnaliseRisco salvarAnaliseRisco;
    private final BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    public ProcessarRetornoListaUseCase(
            ProduzirComandoAnaliseRiscoMotor produzirComandoAnaliseRiscoMotor,
            SalvarAnaliseRisco salvarAnaliseRisco,
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ) {
        this.produzirComandoAnaliseRiscoMotor = produzirComandoAnaliseRiscoMotor;
        this.salvarAnaliseRisco = salvarAnaliseRisco;
        this.buscarAnaliseRiscoPorId = buscarAnaliseRiscoPorId;
    }

    public void executar(
            UUID analiseId,
            Boolean emListaPermissiva,
            Boolean emListaRestritiva
    ){
        try {
            var analiseRisco = registrarEtapa(analiseId,emListaPermissiva,emListaRestritiva);
            produzirComandoAnaliseRiscoMotor.executar(analiseRisco);
        }catch (AnaliseRiscoNaoEncontradaException exception){
            log.info("Etapa de Lista já concluída para a análise de risco: {}", analiseId);
        }
    }

    private AnaliseRisco registrarEtapa(
            UUID analiseId,
            Boolean emListaPermissiva,
            Boolean emListaRestritiva
    ){
        var analiseRisco = buscarAnaliseRiscoPorId.executar(analiseId)
                .orElseThrow(() -> new AnaliseRiscoNaoEncontradaException("Análise de risco não encontrada"));

        if(analiseRisco.getSituacao().equals(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA)){
            throw new AnaliseRiscoDuplicadaException("Etapa de Lista já concluída para a análise de risco");
        }

        analiseRisco.setEmListaPermissiva(emListaPermissiva);
        analiseRisco.setEmListaRestritiva(emListaRestritiva);
        analiseRisco.setDataHoraEvento(Instant.now());
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);

        return salvarAnaliseRisco.executar(analiseRisco);
    }
}
