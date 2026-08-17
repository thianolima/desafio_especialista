package br.com.thianolima.infrastructure.sqs.producer;

import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoMotor;
import br.com.thianolima.infrastructure.sqs.dto.RetornoAnaliseRiscoMotorDto;
import brave.Tracer;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class ProduzirRetornoAnaliseRiscoMotorImpl implements ProduzirRetornoAnaliseRiscoMotor {

    private final String nomeFila;
    private final Tracer tracer;
    private final SqsTemplate sqsTemplate;

    public ProduzirRetornoAnaliseRiscoMotorImpl(
            @Value("${spring.cloud.aws.sqs.queue.retorno-analiserisco-motor}")
            String nomeFila,
            Tracer tracer,
            SqsTemplate sqsTemplate
    ) {
        this.nomeFila = nomeFila;
        this.tracer = tracer;
        this.sqsTemplate = sqsTemplate;
    }

    @Override
    public void executar(
            UUID analiseId,
            Integer pontos,
            ClassificaoRiscoEnum classificaoRisco
    ) {
        log.info("INICIO - Produzir Retorno Analise Risco Motor");

        var currentSpan = tracer.currentSpan();
        var traceId =  currentSpan.context().traceIdString();
        var spanId = currentSpan.context().spanIdString();
        RetornoAnaliseRiscoMotorDto mensagem = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        sqsTemplate.send(options -> options
                .queue(nomeFila)
                .header("traceId", traceId)
                .header("spanId", spanId)
                .payload(mensagem)
        );

        log.info("FIM - Produzir Retorno Analise Risco Motor");
    }
}
