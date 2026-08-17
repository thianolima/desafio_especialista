package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoDuplicadaException;
import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import lombok.extern.slf4j.Slf4j;

import java.time.Instant;
import java.util.UUID;

@Slf4j
public class ProcessarRetornoMotorUseCase {

    private final SalvarAnaliseRisco salvarAnaliseRisco;
    private final BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    public ProcessarRetornoMotorUseCase(
            SalvarAnaliseRisco salvarAnaliseRisco,
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ) {
        this.salvarAnaliseRisco = salvarAnaliseRisco;
        this.buscarAnaliseRiscoPorId = buscarAnaliseRiscoPorId;
    }

    public void executar(
            UUID analiseId,
            Integer pontos,
            ClassificaoRiscoEnum classificacaoRisco
    ) {
        try {
            var analiseRisco = registrarEtapa(analiseId, pontos, classificacaoRisco);
            analiseRisco.setSituacao(analisarRisco(classificacaoRisco));
            analiseRisco.setDataHoraEvento(Instant.now());
            salvarAnaliseRisco.executar(analiseRisco);
        } catch (AnaliseRiscoNaoEncontradaException exception) {
            log.info("Etapa de Lista já concluída para a análise de risco: {}", analiseId);
        }
    }

    private SituacaoAnaliseRiscoEnum analisarRisco(
            ClassificaoRiscoEnum classificacaoRisco
    ){
        if (classificacaoRisco.equals(ClassificaoRiscoEnum.ALTO))
            return SituacaoAnaliseRiscoEnum.REPROVADA;

        return SituacaoAnaliseRiscoEnum.APROVADA;
    }

    private AnaliseRisco registrarEtapa(
            UUID analiseId,
            Integer pontos,
            ClassificaoRiscoEnum classificacaoRisco
    ){
        var analiseRisco = buscarAnaliseRiscoPorId.executar(analiseId)
                .orElseThrow(() -> new AnaliseRiscoNaoEncontradaException("Análise de risco não encontrada"));

        if(analiseRisco.getSituacao().equals(SituacaoAnaliseRiscoEnum.MOTOR_PROCESSADO)){
            throw new AnaliseRiscoDuplicadaException("Etapa de Motor já concluída para a análise de risco");
        }

        analiseRisco.setPontos(pontos);
        analiseRisco.setClassificaoRisco(classificacaoRisco);
        analiseRisco.setDataHoraEvento(Instant.now());
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.MOTOR_PROCESSADO);

        return salvarAnaliseRisco.executar(analiseRisco);
    }
}
