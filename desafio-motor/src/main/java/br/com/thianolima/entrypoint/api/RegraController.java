package br.com.thianolima.entrypoint.api;

import br.com.thianolima.core.usecase.AlterarRegraUseCase;
import br.com.thianolima.core.usecase.ExcluirRegraUseCase;
import br.com.thianolima.core.usecase.InserirRegraUseCase;
import br.com.thianolima.core.usecase.ListarRegrasUseCase;
import br.com.thianolima.entrypoint.api.request.RegraRequest;
import br.com.thianolima.entrypoint.api.response.RegraResponse;
import br.com.thianolima.entrypoint.api.response.RegrasPorTipoTransacaoResponse;
import io.micrometer.tracing.ScopedSpan;
import io.micrometer.tracing.Tracer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/regras")
@RequiredArgsConstructor
public class RegraController {

    private final Tracer tracer;
    private final InserirRegraUseCase inserirRegraUseCase;
    private final AlterarRegraUseCase alterarRegraUseCase;
    private final ExcluirRegraUseCase excluirRegraUseCase;
    private final ListarRegrasUseCase listarRegrasUseCase;

    @GetMapping
    public ResponseEntity<?> listar() {
        ScopedSpan span = tracer.startScopedSpan("regras-listar");
        try {
            var regras = listarRegrasUseCase.executar();
            var response = new RegrasPorTipoTransacaoResponse(regras);
            return ResponseEntity.ok(response);
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        }finally {
            span.end();
        }
    }

    @PostMapping
    public ResponseEntity<RegraResponse> inserir(
            @RequestBody @Valid RegraRequest request
    ){
        ScopedSpan span = tracer.startScopedSpan("regras-inserir");
        try{
            var regraSalva = inserirRegraUseCase.executar(request.toModel());
            return ResponseEntity.ok(new RegraResponse(regraSalva));
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        } finally {
            span.end();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegraResponse> alterar(
            @RequestBody @Valid RegraRequest request,
            @PathVariable(value = "id") Long regraId
    ){
        ScopedSpan span = tracer.startScopedSpan("regras-alterar");
        try{
            var novaRegra = request.toModel();
            novaRegra.setId(regraId);
            var regraSalva = alterarRegraUseCase.executar(novaRegra);
            return ResponseEntity.ok(new RegraResponse(regraSalva));
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        } finally {
            span.end();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(
            @PathVariable(value = "id") Long regraId
    ){
        ScopedSpan span = tracer.startScopedSpan("regras-excluir");
        try{
            excluirRegraUseCase.executar(regraId);
            return ResponseEntity.ok().build();
        } catch (Exception exception) {
            log.error("ERRO: {}", exception.getMessage());
            throw exception;
        } finally {
            span.end();
        }
    }
}
