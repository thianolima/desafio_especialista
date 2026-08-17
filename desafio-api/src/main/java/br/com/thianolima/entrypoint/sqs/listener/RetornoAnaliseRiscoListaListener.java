package br.com.thianolima.entrypoint.sqs.listener;

import br.com.thianolima.core.usecase.ProcessarRetornoListaUseCase;
import br.com.thianolima.entrypoint.sqs.dto.RetornoAnaliseRiscoListaDto;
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
public class RetornoAnaliseRiscoListaListener {
    private final ObjectMapper objectMapper;
    private final Tracer tracer;
    private final ProcessarRetornoListaUseCase processarRetornoListaUseCase;

    @SqsListener(
            value = "${spring.cloud.aws.sqs.queue.retorno-analiserisco-lista}",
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

        Span newSpan = tracer.newChild(context).name("retorno-analise-risco-lista").start();

        try (Tracer.SpanInScope ws = tracer.withSpanInScope(newSpan)) {
            log.info("INICIO - Listener Retorno Analise Risco Lista: {}", mensagem);
            var retornoAnaliseRiscoListaDto = objectMapper.readValue(mensagem, RetornoAnaliseRiscoListaDto.class);
            processarRetornoListaUseCase.executar(
                    retornoAnaliseRiscoListaDto.getAnaliseId(),
                    retornoAnaliseRiscoListaDto.getEmListaPermissiva(),
                    retornoAnaliseRiscoListaDto.getEmListaRestritiva()
            );
            log.info("FIM - Listener Retorno Analise Risco Lista: {}", retornoAnaliseRiscoListaDto);
        } catch (Exception exception) {
            log.error("ERRO - Listener Retorno Analise Risco Lista {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            newSpan.finish();
        }
    }
}
