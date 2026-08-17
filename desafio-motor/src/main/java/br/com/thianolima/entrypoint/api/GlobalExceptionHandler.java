package br.com.thianolima.entrypoint.api;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.exception.RegraInvalidaException;
import br.com.thianolima.core.exception.RegraNaoEncontradaException;
import br.com.thianolima.entrypoint.api.response.ErroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraDuplicadaException.class)
    public ResponseEntity<Map<String, Object>> handleRegraDuplicada(RegraDuplicadaException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of(
                        "status", HttpStatus.CONFLICT.value(),
                        "erro", "Regra Duplicada",
                        "mensagem", ex.getMessage()
                ));
    }

    @ExceptionHandler(RegraNaoEncontradaException.class)
    public ResponseEntity<Map<String, Object>> handleRegraNaoEncontradaException(RegraNaoEncontradaException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "status", HttpStatus.CONFLICT.value(),
                        "erro", "Dados Invalidos",
                        "mensagem", ex.getMessage()
                ));
    }

    @ExceptionHandler(RegraInvalidaException.class)
    public ResponseEntity<Map<String, Object>> handleRegraInvalidaException(RegraInvalidaException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of(
                        "status", HttpStatus.CONFLICT.value(),
                        "erro", "Dados Invalidos",
                        "mensagem", ex.getMessage()
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        String mensagens = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> String.format("O campo '%s' %s", err.getField(), err.getDefaultMessage()))
                .collect(Collectors.joining("; "));

        var erro = ErroResponse.criar(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de Validação nos Dados de Entrada",
                mensagens
        );
        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> handleJsonException(HttpMessageNotReadableException ex) {
        var erro = ErroResponse.criar(
                HttpStatus.BAD_REQUEST.value(),
                "Formato JSON Inválido",
                "O corpo da requisição é inválido ou contém valores de Enum não suportados."
        );
        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleGenericException(Exception ex) {
        var erro = ErroResponse.criar(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro Interno",
                "Ocorreu um erro inesperado ao processar a requisição."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
