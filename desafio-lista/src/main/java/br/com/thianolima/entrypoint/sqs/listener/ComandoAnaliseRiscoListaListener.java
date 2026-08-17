package br.com.thianolima.entrypoint.sqs.listener;

import br.com.thianolima.core.usecase.ProcessarAnaliseRiscoListaUseCase;
import br.com.thianolima.entrypoint.sqs.dto.ComandoAnaliseRiscoListaDto;
import brave.Span;
import brave.Tracer;
import brave.propagation.TraceContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ComandoAnaliseRiscoListaListener {

    private final ObjectMapper objectMapper;
    private final Tracer tracer;
    private final ProcessarAnaliseRiscoListaUseCase processarAnaliseRiscoListaUseCase;

    @SqsListener(
            value = "${spring.cloud.aws.sqs.queue.comando-analiserisco-lista}",
            factory = "defaultSqsMessageListenerContainerFactory"
    )
    public void receberMensagem(
            String mensagem,
            @Header("traceId") String traceId,
            @Header("spanId") String spanId
    ){
        TraceContext context = TraceContext.newBuilder()
                .traceId(Long.parseUnsignedLong(traceId, 16))
                .spanId(Long.parseUnsignedLong(spanId, 16))
                .sampled(true)
                .build();

        Span newSpan = tracer.newChild(context).name("comando-analise-risco-lista").start();

        try (Tracer.SpanInScope ws = tracer.withSpanInScope(newSpan)) {
            log.info("INICIO - Listener Comando Analise Risco Lista: {}", mensagem);
            var comandoAnaliseRiscoListaDto = objectMapper.readValue(mensagem, ComandoAnaliseRiscoListaDto.class);
            processarAnaliseRiscoListaUseCase.executar(
                    comandoAnaliseRiscoListaDto.getAnaliseId(),
                    comandoAnaliseRiscoListaDto.getCpf(),
                    comandoAnaliseRiscoListaDto.getIp(),
                    comandoAnaliseRiscoListaDto.getDeviceId()
            );
            log.info("FIM - Listener Comando Analise Risco Lista: {}", comandoAnaliseRiscoListaDto);
        } catch (Exception exception) {
            log.error("ERRO - Listener Comando Analise Risco Lista {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            newSpan.finish();
        }
    }
}
