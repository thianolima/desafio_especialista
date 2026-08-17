package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import br.com.thianolima.infrastructure.database.entity.AnaliseRiscoEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Slf4j
@Service
@RequiredArgsConstructor
public class SalvarAnaliseRiscoImpl implements SalvarAnaliseRisco {

    private static final String TABLE_NAME = "AnaliseRisco";
    private final DynamoDbEnhancedClient enhancedClient;

    @Override
    public AnaliseRisco executar(AnaliseRisco analiseRisco) {
        log.info(
                "Salvando análise. analiseId={}, dataHoraEvento={}",
                analiseRisco.getAnaliseId(),
                analiseRisco.getDataHoraEvento()
        );

        var novaAnaliseRisco = new AnaliseRiscoEntity(analiseRisco);
        DynamoDbTable<AnaliseRiscoEntity> tabela = enhancedClient.table(
                TABLE_NAME,
                TableSchema.fromBean(AnaliseRiscoEntity.class)
        );
        tabela.putItem(novaAnaliseRisco);
        return analiseRisco;
    }
}
