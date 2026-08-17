package br.com.thianolima.entrypoint.api.request;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("AnaliseRiscoRequest - Testes Unitários")
class AnaliseRiscoRequestTest {

    private AnaliseRiscoRequest request;
    private UUID deviceId;
    private String cpf;
    private String ip;
    private String traceId;
    private String spanId;
    private BigDecimal valorTransacao;

    @BeforeEach
    void setUp() {
        deviceId = UUID.randomUUID();
        cpf = "12345678900";
        ip = "192.168.1.1";
        traceId = "trace-123";
        spanId = "span-456";
        valorTransacao = new BigDecimal("150.50");

        request = new AnaliseRiscoRequest();
        request.cpf = cpf;
        request.ip = ip;
        request.deviceId = deviceId;
        request.tipoTransacao = TipoTransacaoEnum.PIX;
        request.valorTransacao = valorTransacao;
    }

    @Test
    @DisplayName("Deve converter Request para Model com sucesso")
    void deveConverterRequestParaModelComSucesso() {
        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo)
                .isNotNull()
                .satisfies(m -> {
                    assertThat(m.getTraceId()).isEqualTo(traceId);
                    assertThat(m.getSpanId()).isEqualTo(spanId);
                    assertThat(m.getCpf()).isEqualTo(cpf);
                    assertThat(m.getIp()).isEqualTo(ip);
                    assertThat(m.getDeviceId()).isEqualTo(deviceId);
                    assertThat(m.getTipoTransacao()).isEqualTo(TipoTransacaoEnum.PIX);
                    assertThat(m.getValorTransacao()).isEqualByComparingTo(valorTransacao);
                });
    }

    @Test
    @DisplayName("Deve gerar UUID automaticamente ao converter para Model")
    void deveGerarUUIDAutomaticamenteAoConverterParaModel() {
        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo.getAnaliseId()).isNotNull();
    }

    @Test
    @DisplayName("Deve acessar CPF via getter")
    void deveAcessarCpfViaGetter() {
        // Act
        String cpfObtido = request.getCpf();

        // Assert
        assertThat(cpfObtido).isEqualTo(cpf);
    }

    @Test
    @DisplayName("Deve acessar IP via getter")
    void deveAcessarIpViaGetter() {
        // Act
        String ipObtido = request.getIp();

        // Assert
        assertThat(ipObtido).isEqualTo(ip);
    }

    @Test
    @DisplayName("Deve acessar deviceId via getter")
    void deveAcessarDeviceIdViaGetter() {
        // Act
        UUID deviceIdObtido = request.getDeviceId();

        // Assert
        assertThat(deviceIdObtido).isEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve acessar tipoTransacao via getter")
    void deveAcessarTipoTransacaoViaGetter() {
        // Act
        TipoTransacaoEnum tipoObtido = request.getTipoTransacao();

        // Assert
        assertThat(tipoObtido).isEqualTo(TipoTransacaoEnum.PIX);
    }

    @Test
    @DisplayName("Deve acessar valorTransacao via getter")
    void deveAcessarValorTransacaoViaGetter() {
        // Act
        BigDecimal valorObtido = request.getValorTransacao();

        // Assert
        assertThat(valorObtido).isEqualByComparingTo(valorTransacao);
    }

    @Test
    @DisplayName("Deve manter propriedades após conversão para Model")
    void deveMantterPropriedadesAposConversao() {
        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert - Todos os dados do request devem estar no modelo
        assertThat(modelo.getCpf()).isEqualTo(request.getCpf());
        assertThat(modelo.getIp()).isEqualTo(request.getIp());
        assertThat(modelo.getDeviceId()).isEqualTo(request.getDeviceId());
        assertThat(modelo.getTipoTransacao()).isEqualTo(request.getTipoTransacao());
        assertThat(modelo.getValorTransacao()).isEqualByComparingTo(request.getValorTransacao());
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes tipos de transacao")
    void deveTrabalharComDiferentesTiposTransacao() {
        // Arrange
        TipoTransacaoEnum[] tipos = {TipoTransacaoEnum.PIX, TipoTransacaoEnum.TED, TipoTransacaoEnum.CARTAO};

        for (TipoTransacaoEnum tipo : tipos) {
            request.tipoTransacao = tipo;

            // Act
            AnaliseRisco modelo = request.toModel(traceId, spanId);

            // Assert
            assertThat(modelo.getTipoTransacao()).isEqualTo(tipo);
        }
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes valores de transacao")
    void deveTrabalharComDiferentesValoresTransacao() {
        // Arrange
        BigDecimal[] valores = {
                new BigDecimal("0.01"),
                new BigDecimal("100.00"),
                new BigDecimal("999.99"),
                new BigDecimal("100000.50")
        };

        for (BigDecimal valor : valores) {
            request.valorTransacao = valor;

            // Act
            AnaliseRisco modelo = request.toModel(traceId, spanId);

            // Assert
            assertThat(modelo.getValorTransacao()).isEqualByComparingTo(valor);
        }
    }

    @Test
    @DisplayName("Deve manter dataHoraEvento ao converter para Model")
    void deveMantterDataHoraEventoAoConverterParaModel() {
        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo.getDataHoraEvento()).isNotNull();
    }

    @Test
    @DisplayName("Deve converter com CPF diferente")
    void deveConverterComCpfDiferente() {
        // Arrange
        String outroCpf = "98765432100";
        request.cpf = outroCpf;

        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo.getCpf()).isEqualTo(outroCpf);
        assertThat(modelo.getCpf()).isNotEqualTo(cpf);
    }

    @Test
    @DisplayName("Deve converter com IP diferente")
    void deveConverterComIpDiferente() {
        // Arrange
        String outroIp = "10.0.0.1";
        request.ip = outroIp;

        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo.getIp()).isEqualTo(outroIp);
        assertThat(modelo.getIp()).isNotEqualTo(ip);
    }

    @Test
    @DisplayName("Deve converter com deviceId diferente")
    void deveConverterComDeviceIdDiferente() {
        // Arrange
        UUID outroDeviceId = UUID.randomUUID();
        request.deviceId = outroDeviceId;

        // Act
        AnaliseRisco modelo = request.toModel(traceId, spanId);

        // Assert
        assertThat(modelo.getDeviceId()).isEqualTo(outroDeviceId);
        assertThat(modelo.getDeviceId()).isNotEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve converter com diferentes traceIds")
    void deveConverterComDiferentesTraceIds() {
        // Arrange
        String[] traceIds = {"trace-1", "trace-2", "trace-xyz", "trace-abc123"};

        for (String id : traceIds) {
            // Act
            AnaliseRisco modelo = request.toModel(id, spanId);

            // Assert
            assertThat(modelo.getTraceId()).isEqualTo(id);
        }
    }

    @Test
    @DisplayName("Deve converter com diferentes spanIds")
    void deveConverterComDiferentesSpanIds() {
        // Arrange
        String[] spanIds = {"span-1", "span-2", "span-xyz", "span-abc123"};

        for (String id : spanIds) {
            // Act
            AnaliseRisco modelo = request.toModel(traceId, id);

            // Assert
            assertThat(modelo.getSpanId()).isEqualTo(id);
        }
    }
}
