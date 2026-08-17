package br.com.thianolima.entrypoint.sqs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class ComandoAnaliseRiscoListaDto {
    UUID analiseId;
    String cpf;
    String ip;
    UUID deviceId;
}
