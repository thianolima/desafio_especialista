package br.com.thianolima.infrastructure.sqs.dto;

import br.com.thianolima.core.model.TipoTransacaoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class ComandoAnaliseRiscoMotorDto {
    UUID analiseId;
    TipoTransacaoEnum tipoTransacao;
    BigDecimal valorTransacao;
    Boolean emListaPermissiva;
    Boolean emListaRestritiva;
}
