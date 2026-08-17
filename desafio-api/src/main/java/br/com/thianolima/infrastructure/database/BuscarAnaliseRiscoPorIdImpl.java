package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import br.com.thianolima.infrastructure.database.entity.AnaliseRiscoEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarAnaliseRiscoPorIdImpl implements BuscarAnaliseRiscoPorId {

    private static final String TABLE_NAME = "AnaliseRisco";
    private final DynamoDbEnhancedClient enhancedClient;

    @Override
    public Optional<AnaliseRisco> executar(UUID analiseId) {
        log.info(
                "Buscando análise de risco id={}",
                analiseId
        );

        DynamoDbTable<AnaliseRiscoEntity> tabela = enhancedClient.table(
                TABLE_NAME,
                TableSchema.fromBean(AnaliseRiscoEntity.class)
        );

        var key = Key.builder()
                .partitionValue(analiseId.toString())
                .build();

        var resultado = tabela.query(r -> r
                .queryConditional(QueryConditional.keyEqualTo(key))
                .scanIndexForward(false)
                .limit(1)
        );

        return resultado.items()
                .stream()
                .map(AnaliseRiscoEntity::toModel)
                .findFirst();
    }
}
