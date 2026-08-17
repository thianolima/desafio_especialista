package br.com.thianolima.infrastructure.sqs.producer;

import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoLista;
import br.com.thianolima.infrastructure.sqs.dto.RetornoAnaliseRiscoListaDto;
import brave.Tracer;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class ProduzirRetornoAnaliseRiscoListaImpl implements ProduzirRetornoAnaliseRiscoLista {

    private final String nomeFila;
    private final Tracer tracer;
    private final SqsTemplate sqsTemplate;

    public ProduzirRetornoAnaliseRiscoListaImpl(
            @Value("${spring.cloud.aws.sqs.queue.retorno-analiserisco-lista}")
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
            Boolean emListaPermissiva,
            Boolean emListaRestritiva
    ) {
        log.info(
                "INICIO - Produzir Retorno Analise Risco Lista: analiseId{}, emListaPermissiva={}, emListaRestritiva={}",
                analiseId, emListaPermissiva, emListaRestritiva
        );

        var currentSpan = tracer.currentSpan();
        var traceId =  currentSpan.context().traceIdString();
        var spanId = currentSpan.context().spanIdString();
        RetornoAnaliseRiscoListaDto mensagem = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        sqsTemplate.send(options -> options
                .queue(nomeFila)
                .header("traceId", traceId)
                .header("spanId", spanId)
                .payload(mensagem)
        );

        log.info(
                "FIM - Produzir Retorno Analise Risco Lista: Payload{}",
                mensagem
        );
    }
}
