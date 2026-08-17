package br.com.thianolima.entrypoint.sqs.dto;

import br.com.thianolima.core.model.TipoTransacaoEnum;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class ComandoAnaliseRiscoMotorDto {
    UUID analiseId;
    TipoTransacaoEnum tipoTransacao;
    BigDecimal valorTransacao;
    Boolean emListaPermissiva;
    Boolean emListaRestritiva;
}
