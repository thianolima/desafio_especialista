package br.com.thianolima.entrypoint.api;

import br.com.thianolima.core.usecase.BuscarUltimaEtapaAnaliseRiscoUseCase;
import br.com.thianolima.core.usecase.IniciarAnaliseRiscoUseCase;
import br.com.thianolima.entrypoint.api.request.AnaliseRiscoRequest;
import br.com.thianolima.entrypoint.api.response.AnaliseRiscoResponse;
import io.micrometer.tracing.ScopedSpan;
import io.micrometer.tracing.Tracer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/analises")
@RequiredArgsConstructor
public class AnaliseRiscoController {

    private final Tracer tracer;
    private final IniciarAnaliseRiscoUseCase iniciarAnaliseRiscoUseCase;
    private final BuscarUltimaEtapaAnaliseRiscoUseCase buscarUltimaEtapaAnaliseRiscoUseCase;

    @PostMapping
    public ResponseEntity<AnaliseRiscoResponse> inciiar(
            @RequestBody @Valid AnaliseRiscoRequest request
    ){
        ScopedSpan span = tracer.startScopedSpan("analiserisco-inserir");
        try{
            log.info("INICIO - Iniciar Analise Risco: {}", request);
            var analiseRisco = request.toModel(
                    tracer.currentSpan().context().traceId(),
                    tracer.currentSpan().context().spanId()
            );
            analiseRisco = iniciarAnaliseRiscoUseCase.executar(analiseRisco);
            var response = new AnaliseRiscoResponse(analiseRisco);
            log.info("FIM - Iniciar Analise Risco");
            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        } finally {
            span.end();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> consultar(
            @PathVariable(value = "id") UUID analiseId
    ){
        ScopedSpan span = tracer.startScopedSpan("analiserisco-inserir");
        try{
            log.info("INICIO - Consulta Analise Risco:");
            var analiseRisco = buscarUltimaEtapaAnaliseRiscoUseCase.executar(analiseId);
            var response = new AnaliseRiscoResponse(analiseRisco);
            log.info("FIM - Consulta Analise Risco");
            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        } finally {
            span.end();
        }
    }

}
