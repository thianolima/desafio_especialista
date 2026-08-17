package br.com.thianolima.infrastructure.sqs.producer;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoMotor;
import br.com.thianolima.infrastructure.sqs.dto.ComandoAnaliseRiscoMotorDto;
import brave.Tracer;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class ProduzirComandoAnaliseRiscoMotorImpl implements ProduzirComandoAnaliseRiscoMotor {

    private final String nomeFila;
    private final Tracer tracer;
    private final SqsTemplate sqsTemplate;

    public ProduzirComandoAnaliseRiscoMotorImpl(
            @Value("${spring.cloud.aws.sqs.queue.comando-analiserisco-motor}")
            String nomeFila,
            Tracer tracer,
            SqsTemplate sqsTemplate
    ) {
        this.nomeFila = nomeFila;
        this.tracer = tracer;
        this.sqsTemplate = sqsTemplate;
    }

    @Override
    public void executar(AnaliseRisco analiseRisco) {
        log.info(
                "INICIO - Produzir Comando Analise Risco Motor: tipoTransacao={}, valorTransacao={}, emListaPermissiva={}, emListaRestritiva={}",
                analiseRisco.getTipoTransacao(),
                analiseRisco.getValorTransacao(),
                analiseRisco.getEmListaPermissiva(),
                analiseRisco.getEmListaRestritiva()
        );

        var currentSpan = tracer.currentSpan();
        var traceId =  currentSpan.context().traceIdString();
        var spanId = currentSpan.context().spanIdString();
        ComandoAnaliseRiscoMotorDto mensagem =
                new ComandoAnaliseRiscoMotorDto(
                        analiseRisco.getAnaliseId(),
                        analiseRisco.getTipoTransacao(),
                        analiseRisco.getValorTransacao(),
                        analiseRisco.getEmListaPermissiva(),
                        analiseRisco.getEmListaRestritiva()
                );

        sqsTemplate.send(options -> options
                .queue(nomeFila)
                .header("traceId", traceId)
                .header("spanId", spanId)
                .payload(mensagem)
        );

        log.info(
                "FIM - Produzir Comando Analise Risco Motor: Payload{}",
                mensagem
        );
    }
}
