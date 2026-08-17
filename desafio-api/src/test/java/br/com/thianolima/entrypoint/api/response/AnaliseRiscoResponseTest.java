package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("AnaliseRiscoResponse - Testes Unitários")
class AnaliseRiscoResponseTest {

    private AnaliseRisco analiseRisco;
    private UUID analiseId;
    private UUID deviceId;
    private SituacaoAnaliseRiscoEnum situacao;
    private Instant dataHoraEvento;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        deviceId = UUID.randomUUID();
        situacao = SituacaoAnaliseRiscoEnum.APROVADA;
        dataHoraEvento = Instant.now();

        analiseRisco = new AnaliseRisco(
                analiseId,
                "trace-123",
                "span-456",
                "12345678900",
                "192.168.1.1",
                deviceId,
                TipoTransacaoEnum.PIX,
                new BigDecimal("100.00"),
                false,
                false,
                null,
                0,
                situacao,
                dataHoraEvento
        );
    }

    @Test
    @DisplayName("Deve criar Response a partir de AnaliseRisco com sucesso")
    void deveCriarResponseAPartirDeAnaliseRiscoComSucesso() {
        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response)
                .isNotNull()
                .satisfies(r -> {
                    assertThat(r.getAnaliseId()).isEqualTo(analiseId);
                    assertThat(r.getSituacao()).isEqualTo(situacao);
                    assertThat(r.getDataHoraEvento()).isEqualTo(dataHoraEvento);
                });
    }

    @Test
    @DisplayName("Deve acessar analiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Act
        UUID idObtido = response.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar situacao via getter")
    void deveAcessarSituacaoViaGetter() {
        // Arrange
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Act
        SituacaoAnaliseRiscoEnum situacaoObtida = response.getSituacao();

        // Assert
        assertThat(situacaoObtida).isEqualTo(situacao);
    }

    @Test
    @DisplayName("Deve acessar dataHoraEvento via getter")
    void deveAcessarDataHoraEventoViaGetter() {
        // Arrange
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Act
        Instant dataObtida = response.getDataHoraEvento();

        // Assert
        assertThat(dataObtida).isEqualTo(dataHoraEvento);
    }

    @Test
    @DisplayName("Deve mapear corretamente todos os campos do modelo")
    void deveMapearCorretamenteTodosCamposDoModelo() {
        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response.getAnaliseId()).isEqualTo(analiseRisco.getAnaliseId());
        assertThat(response.getSituacao()).isEqualTo(analiseRisco.getSituacao());
        assertThat(response.getDataHoraEvento()).isEqualTo(analiseRisco.getDataHoraEvento());
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes situações")
    void deveTrabalharComDiferentesSituacoes() {
        // Arrange
        SituacaoAnaliseRiscoEnum[] situacoes = {
                SituacaoAnaliseRiscoEnum.APROVADA,
                SituacaoAnaliseRiscoEnum.REPROVADA
        };

        for (SituacaoAnaliseRiscoEnum sit : situacoes) {
            analiseRisco.setSituacao(sit);

            // Act
            AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

            // Assert
            assertThat(response.getSituacao()).isEqualTo(sit);
        }
    }

    @Test
    @DisplayName("Deve preservar analiseId diferente")
    void devePreservarAnaliseIdDiferente() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();
        analiseRisco.setAnaliseId(outroAnaliseId);

        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response.getAnaliseId()).isEqualTo(outroAnaliseId);
        assertThat(response.getAnaliseId()).isNotEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve preservar dataHoraEvento diferente")
    void devePreservarDataHoraEventoDiferente() {
        // Arrange
        Instant outraData = Instant.now().plusSeconds(3600);
        analiseRisco.setDataHoraEvento(outraData);

        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response.getDataHoraEvento()).isEqualTo(outraData);
        assertThat(response.getDataHoraEvento()).isNotEqualTo(dataHoraEvento);
    }

    @Test
    @DisplayName("Deve criar Response mesmo quando situacao é null")
    void deveCriarResponseMesmoQuandoSituacaoEhNull() {
        // Arrange
        analiseRisco.setSituacao(null);

        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getSituacao()).isNull();
    }

    @Test
    @DisplayName("Deve criar Response mesmo quando dataHoraEvento é null")
    void deveCriarResponseMesmoQuandoDataHoraEventoEhNull() {
        // Arrange
        analiseRisco.setDataHoraEvento(null);

        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getDataHoraEvento()).isNull();
    }

    @Test
    @DisplayName("Deve criar Response mesmo quando analiseId é null")
    void deveCriarResponseMesmoQuandoAnaliseIdEhNull() {
        // Arrange
        analiseRisco.setAnaliseId(null);

        // Act
        AnaliseRiscoResponse response = new AnaliseRiscoResponse(analiseRisco);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getAnaliseId()).isNull();
    }
}
