package br.com.thianolima.entrypoint.api.response;

import java.time.LocalDateTime;

public record ErroResponse(
        String titulo,
        int status,
        String mensagem,
        LocalDateTime timestamp
) {
    public static ErroResponse criar(int status, String titulo, String mensagem) {
        return new ErroResponse(titulo, status, mensagem, LocalDateTime.now());
    }
}