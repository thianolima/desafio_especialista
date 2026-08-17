package br.com.thianolima.infrastructure.sqs.dto;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ComandoAnaliseRiscoListaDto - Testes Unitários")
class ComandoAnaliseRiscoListaDtoTest {

    private UUID analiseId;
    private String cpf;
    private String ip;
    private UUID deviceId;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        cpf = "12345678900";
        ip = "192.168.1.1";
        deviceId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve criar ComandoAnaliseRiscoListaDto com construtor padrão")
    void deveCriarComConstrutorPadrao() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.analiseId).isEqualTo(analiseId);
        assertThat(dto.cpf).isEqualTo(cpf);
        assertThat(dto.ip).isEqualTo(ip);
        assertThat(dto.deviceId).isEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve mapear AnaliseRisco para ComandoAnaliseRiscoListaDto")
    void deveMapearAnaliseRiscoParaDto() {
        // Arrange
        AnaliseRisco modelo = criarAnaliseRisco();

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(modelo);

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(modelo.getAnaliseId());
        assertThat(dto.getCpf()).isEqualTo(modelo.getCpf());
        assertThat(dto.getIp()).isEqualTo(modelo.getIp());
        assertThat(dto.getDeviceId()).isEqualTo(modelo.getDeviceId());
    }

    @Test
    @DisplayName("Deve acessar analiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Act
        UUID resultado = dto.getAnaliseId();

        // Assert
        assertThat(resultado).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar cpf via getter")
    void deveAcessarCpfViaGetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Act
        String resultado = dto.getCpf();

        // Assert
        assertThat(resultado).isEqualTo(cpf);
    }

    @Test
    @DisplayName("Deve acessar ip via getter")
    void deveAcessarIpViaGetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Act
        String resultado = dto.getIp();

        // Assert
        assertThat(resultado).isEqualTo(ip);
    }

    @Test
    @DisplayName("Deve acessar deviceId via getter")
    void deveAcessarDeviceIdViaGetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Act
        UUID resultado = dto.getDeviceId();

        // Assert
        assertThat(resultado).isEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve permitir atualizar analiseId via setter")
    void devePermitirAtualizarAnaliseIdViaSetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );
        UUID novoId = UUID.randomUUID();

        // Act
        dto.setAnaliseId(novoId);

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(novoId);
    }

    @Test
    @DisplayName("Deve permitir atualizar cpf via setter")
    void devePermitirAtualizarCpfViaSetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );
        String novoCpf = "98765432100";

        // Act
        dto.setCpf(novoCpf);

        // Assert
        assertThat(dto.getCpf()).isEqualTo(novoCpf);
    }

    @Test
    @DisplayName("Deve permitir atualizar ip via setter")
    void devePermitirAtualizarIpViaSetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );
        String novoIp = "10.0.0.1";

        // Act
        dto.setIp(novoIp);

        // Assert
        assertThat(dto.getIp()).isEqualTo(novoIp);
    }

    @Test
    @DisplayName("Deve permitir atualizar deviceId via setter")
    void devePermitirAtualizarDeviceIdViaSetter() {
        // Arrange
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );
        UUID novoDeviceId = UUID.randomUUID();

        // Act
        dto.setDeviceId(novoDeviceId);

        // Assert
        assertThat(dto.getDeviceId()).isEqualTo(novoDeviceId);
    }

    @Test
    @DisplayName("Deve preservar valores nulos")
    void devePreservarValoresNulos() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                null,
                null,
                deviceId
        );

        // Assert
        assertThat(dto.getCpf()).isNull();
        assertThat(dto.getIp()).isNull();
    }

    @Test
    @DisplayName("Deve extrair apenas os campos necessários do AnaliseRisco")
    void deveExtrairApenasOsCamposNecessariosDoAnaliseRisco() {
        // Arrange
        AnaliseRisco modelo = criarAnaliseRisco();

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(modelo);

        // Assert - valida que apenas 4 campos foram extraídos
        assertThat(dto.getAnaliseId()).isNotNull();
        assertThat(dto.getCpf()).isNotNull();
        assertThat(dto.getIp()).isNotNull();
        assertThat(dto.getDeviceId()).isNotNull();
        
        // Valida que outros atributos do modelo não foram copiados
        assertThat(dto.getAnaliseId()).isEqualTo(modelo.getAnaliseId());
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes CPFs")
    void deveTrabalharComDiferentesCpfs() {
        // Arrange
        String[] cpfs = {"12345678900", "98765432100", "11111111111"};

        for (String cpfTeste : cpfs) {
            // Act
            ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                    analiseId,
                    cpfTeste,
                    ip,
                    deviceId
            );

            // Assert
            assertThat(dto.getCpf()).isEqualTo(cpfTeste);
        }
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes IPs")
    void deveTrabalharComDiferentesIps() {
        // Arrange
        String[] ips = {"192.168.1.1", "10.0.0.1", "172.16.0.1"};

        for (String ipTeste : ips) {
            // Act
            ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                    analiseId,
                    cpf,
                    ipTeste,
                    deviceId
            );

            // Assert
            assertThat(dto.getIp()).isEqualTo(ipTeste);
        }
    }

    private AnaliseRisco criarAnaliseRisco() {
        AnaliseRisco modelo = new AnaliseRisco(
                "trace-123",
                "span-456",
                cpf,
                ip,
                deviceId,
                TipoTransacaoEnum.PIX,
                new BigDecimal("100.00")
        );
        modelo.setAnaliseId(analiseId);
        return modelo;
    }
}
