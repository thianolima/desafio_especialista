package br.com.thianolima.entrypoint.api.request;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class AnaliseRiscoRequest {
    @NotNull
    String cpf;

    @NotNull
    String ip;

    @NotNull
    UUID deviceId;

    @NotNull
    TipoTransacaoEnum tipoTransacao;

    @DecimalMin(value = "0.01")
    BigDecimal valorTransacao;

    public AnaliseRisco toModel(
            String traceId,
            String spanId
    ){
        return new AnaliseRisco(
                traceId,
                spanId,
                this.cpf,
                this.ip,
                this.deviceId,
                this.tipoTransacao,
                this.valorTransacao
        );
    }
}
