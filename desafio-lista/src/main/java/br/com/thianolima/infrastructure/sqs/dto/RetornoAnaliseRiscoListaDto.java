package br.com.thianolima.infrastructure.sqs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class RetornoAnaliseRiscoListaDto {
    UUID analiseId;
    Boolean emListaPermissiva;
    Boolean emListaRestritiva;
}
