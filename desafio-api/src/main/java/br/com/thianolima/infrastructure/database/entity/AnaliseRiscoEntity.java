package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class AnaliseRiscoEntity {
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
    private Long expiracao;

    @DynamoDbPartitionKey
    public UUID getAnaliseId() {
        return this.analiseId;
    }

    @DynamoDbSortKey
    public Instant getDataHoraEvento() {
        return this.dataHoraEvento;
    }

    private Long getExpiracao(){
        return expiracao != null ? expiracao : Instant.now().plus(30, ChronoUnit.DAYS).getEpochSecond();
    }

    public AnaliseRiscoEntity(AnaliseRisco analiseRisco){
        this.analiseId = analiseRisco.getAnaliseId();
        this.traceId = analiseRisco.getTraceId();
        this.spanId = analiseRisco.getSpanId();
        this.cpf = analiseRisco.getCpf();
        this.ip = analiseRisco.getIp();
        this.deviceId = analiseRisco.getDeviceId();
        this.tipoTransacao = analiseRisco.getTipoTransacao();
        this.valorTransacao = analiseRisco.getValorTransacao();
        this.emListaPermissiva = analiseRisco.getEmListaPermissiva();
        this.emListaRestritiva = analiseRisco.getEmListaRestritiva();
        this.classificaoRisco = analiseRisco.getClassificaoRisco();
        this.pontos = analiseRisco.getPontos();
        this.situacao = analiseRisco.getSituacao();
        this.dataHoraEvento = analiseRisco.getDataHoraEvento();
    }

    public AnaliseRisco toModel(){
        return new AnaliseRisco(
                this.analiseId,
                this.traceId,
                this.spanId,
                this.cpf,
                this.ip,
                this.deviceId,
                this.tipoTransacao,
                this.valorTransacao,
                this.emListaPermissiva,
                this.emListaRestritiva,
                this.classificaoRisco,
                this.pontos,
                this.situacao,
                this.dataHoraEvento
        );
    }
}
