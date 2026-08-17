package br.com.thianolima.entrypoint.sqs.listener;

import br.com.thianolima.core.usecase.ProcessarAnaliseRiscoMotorUseCase;
import br.com.thianolima.entrypoint.sqs.dto.ComandoAnaliseRiscoMotorDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import brave.Span;
import brave.Tracer;
import brave.propagation.TraceContext;

@Slf4j
@Service
@RequiredArgsConstructor
public class ComandoAnaliseRiscoMotorListener {

    private final ObjectMapper objectMapper;
    private final Tracer tracer;
    private final ProcessarAnaliseRiscoMotorUseCase processarAnaliseRiscoMotorUseCase;

    @SqsListener(
            value = "${spring.cloud.aws.sqs.queue.comando-analiserisco-motor}",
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

        Span newSpan = tracer.newChild(context).name("comando-nova-analise-risco").start();

        try (Tracer.SpanInScope ws = tracer.withSpanInScope(newSpan)) {
            log.info("INICIO - Listener Comando Analise Risco Motor");
            var comandoAnaliseRiscoMotorDto = objectMapper.readValue(mensagem, ComandoAnaliseRiscoMotorDto.class);
            processarAnaliseRiscoMotorUseCase.executar(
                    comandoAnaliseRiscoMotorDto.getAnaliseId(),
                    comandoAnaliseRiscoMotorDto.getTipoTransacao(),
                    comandoAnaliseRiscoMotorDto.getValorTransacao(),
                    comandoAnaliseRiscoMotorDto.getEmListaPermissiva(),
                    comandoAnaliseRiscoMotorDto.getEmListaRestritiva()
            );
            log.info("FIM - Listener Comando Analise Risco Motor");
        } catch (Exception exception) {
            log.error("ERRO - Listener Comando Analise Risco Motor: {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            newSpan.finish();
        }
    }
}
