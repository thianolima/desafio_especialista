package br.com.thianolima.infrastructure.sqs.producer;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoLista;
import br.com.thianolima.infrastructure.sqs.dto.ComandoAnaliseRiscoListaDto;
import brave.Tracer;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ProduzirComandoAnaliseRiscoListaImpl implements ProduzirComandoAnaliseRiscoLista {

    private final String nomeFila;
    private final Tracer tracer;
    private final SqsTemplate sqsTemplate;

    public ProduzirComandoAnaliseRiscoListaImpl(
            @Value("${spring.cloud.aws.sqs.queue.comando-analiserisco-lista}")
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
                "INICIO - Produzir Comando Analise Risco Lista: id={}, cpf={}, ip={}, deviceId{}",
                analiseRisco.getAnaliseId(),
                analiseRisco.getCpf(),
                analiseRisco.getIp(),
                analiseRisco.getDeviceId().toString()
        );

        var currentSpan = tracer.currentSpan();
        var traceId =  currentSpan.context().traceIdString();
        var spanId = currentSpan.context().spanIdString();
        ComandoAnaliseRiscoListaDto mensagem = new ComandoAnaliseRiscoListaDto(analiseRisco);

        sqsTemplate.send(options -> options
                .queue(nomeFila)
                .header("traceId", traceId)
                .header("spanId", spanId)
                .payload(mensagem)
        );

        log.info(
                "FIM - Produzir Comando Analise Risco Lista: Payload{}",
                mensagem
        );
    }
}
