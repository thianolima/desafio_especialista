package br.com.thianolima.infrastructure.sqs.dto;

import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class RetornoAnaliseRiscoMotorDto {
    UUID analiseId;
    Integer pontos;
    ClassificaoRiscoEnum classificaoRisco;
}
