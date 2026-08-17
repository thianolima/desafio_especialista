package br.com.thianolima.infrastructure.database;

import br.com.thianolima.core.model.ListaPermissivaRestritiva;
import br.com.thianolima.core.model.TipoListaEnum;
import br.com.thianolima.core.provider.BuscarListaPermissivaRestritiva;
import br.com.thianolima.infrastructure.database.entity.ListaPermissivaRestritivaEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.BatchGetItemEnhancedRequest;
import software.amazon.awssdk.enhanced.dynamodb.model.BatchGetResultPageIterable;
import software.amazon.awssdk.enhanced.dynamodb.model.ReadBatch;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BuscarListaPermissivaRestritivaImpl implements BuscarListaPermissivaRestritiva {

    private static final String TABLE_NAME = "ListaPermissivaRestritiva";
    private final DynamoDbEnhancedClient enhancedClient;

    @Override
    public List<ListaPermissivaRestritiva> executar(
            String cpf,
            String ip,
            UUID device
    ) {
        log.info(
                "Pesquisando nas Listas Permissiva e Restritiva. cpf={}, ip={}, device{}",
                cpf, ip, device
        );

        DynamoDbTable<ListaPermissivaRestritivaEntity> tabela = enhancedClient.table(
                TABLE_NAME,
                TableSchema.fromBean(ListaPermissivaRestritivaEntity.class)
        );

        ReadBatch.Builder<ListaPermissivaRestritivaEntity> batchBuilder =
                ReadBatch.builder(ListaPermissivaRestritivaEntity.class).mappedTableResource(tabela);

        buscarPorCpf(batchBuilder, cpf);
        buscarPorIp(batchBuilder, ip);
        buscarPorDevice(batchBuilder, device);

        BatchGetResultPageIterable resultado = enhancedClient.batchGetItem(
                BatchGetItemEnhancedRequest.builder()
                .readBatches(batchBuilder.build())
                .build()
        );

        return resultado.resultsForTable(tabela).stream()
                .map(listaPermissivaRestritivaEntity -> new ListaPermissivaRestritiva(listaPermissivaRestritivaEntity.getId(), listaPermissivaRestritivaEntity.getTipoLista()))
                .toList();

    }

    private void buscarPorCpf(
            ReadBatch.Builder<ListaPermissivaRestritivaEntity> batchBuilder,
            String cpf
    ) {
        if (cpf == null || cpf.isBlank()) {
            return;
        }

        batchBuilder.addGetItem(
                Key.builder()
                        .partitionValue("CPF#" + cpf)
                        .sortValue(TipoListaEnum.PERMISSIVA.name())
                        .build()
        );

        batchBuilder.addGetItem(
                Key.builder()
                        .partitionValue("CPF#" + cpf)
                        .sortValue(TipoListaEnum.RESTRITIVA.name())
                        .build()
        );
    }

    private void buscarPorIp(
            ReadBatch.Builder<ListaPermissivaRestritivaEntity> batchBuilder,
            String ip
    ) {
        if (ip == null || ip.isBlank()) {
            return;
        }

        batchBuilder.addGetItem(
                Key.builder()
                        .partitionValue("IP#" + ip)
                        .sortValue(TipoListaEnum.RESTRITIVA.name())
                        .build()
        );
    }

    private void buscarPorDevice(
            ReadBatch.Builder<ListaPermissivaRestritivaEntity> batchBuilder,
            UUID device
    ) {
        if (device == null) {
            return;
        }

        batchBuilder.addGetItem(
                Key.builder()
                        .partitionValue("DEVICE#" + device)
                        .sortValue(TipoListaEnum.RESTRITIVA.name())
                        .build()
        );
    }
}
