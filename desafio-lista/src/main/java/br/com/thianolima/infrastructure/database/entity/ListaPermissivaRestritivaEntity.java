package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.TipoListaEnum;
import lombok.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamoDbBean
public class ListaPermissivaRestritivaEntity {
    private String id;
    private TipoListaEnum tipoLista;
    private Long expiracao;
    private Instant criacao;

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }

    @DynamoDbSortKey
    public TipoListaEnum getTipoLista() {
        return tipoLista;
    }

    private Long getExpiracao(){
        return expiracao != null ? expiracao : Instant.now().plus(30, ChronoUnit.DAYS).getEpochSecond();
    }
}
