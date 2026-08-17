package br.com.thianolima.core.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnaliseRisco {
    private UUID analiseId;
    private String traceId;
    private String spanId;
    private String cpf;
    private String ip;
    private UUID deviceId;
    private TipoTransacaoEnum tipoTransacao;
    private BigDecimal valorTransacao;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;
    private ClassificaoRiscoEnum classificaoRisco;
    private Integer pontos;
    private SituacaoAnaliseRiscoEnum situacao;
    private Instant dataHoraEvento;


    public AnaliseRisco(
            String traceId,
            String spanId,
            String cpf,
            String ip,
            UUID deviceId,
            TipoTransacaoEnum tipoTransacao,
            BigDecimal valorTransacao
    ) {
        this.analiseId = UUID.randomUUID();
        this.traceId = traceId;
        this.spanId = spanId;
        this.cpf = cpf;
        this.ip = ip;
        this.deviceId = deviceId;
        this.tipoTransacao = tipoTransacao;
        this.valorTransacao = valorTransacao;
        this.dataHoraEvento = Instant.now();
    }
}
