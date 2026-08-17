package br.com.thianolima.entrypoint.sqs.dto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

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
    @DisplayName("Deve criar ComandoAnaliseRiscoListaDto com sucesso")
    void deveCriarComandoAnaliseRiscoListaDtoComSucesso() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getAnaliseId()).isEqualTo(analiseId);
        assertThat(dto.getCpf()).isEqualTo(cpf);
        assertThat(dto.getIp()).isEqualTo(ip);
        assertThat(dto.getDeviceId()).isEqualTo(deviceId);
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
        UUID idObtido = dto.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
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
        String cpfObtido = dto.getCpf();

        // Assert
        assertThat(cpfObtido).isEqualTo(cpf);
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
        String ipObtido = dto.getIp();

        // Assert
        assertThat(ipObtido).isEqualTo(ip);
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
        UUID deviceIdObtido = dto.getDeviceId();

        // Assert
        assertThat(deviceIdObtido).isEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve permitir cpf null")
    void devePermitirCpfNull() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                null,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getCpf()).isNull();
    }

    @Test
    @DisplayName("Deve permitir ip null")
    void devePermitirIpNull() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                null,
                deviceId
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getIp()).isNull();
    }

    @Test
    @DisplayName("Deve permitir deviceId null")
    void devePermitirDeviceIdNull() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                null
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getDeviceId()).isNull();
    }

    @Test
    @DisplayName("Deve permitir analiseId null")
    void devePermitirAnaliseIdNull() {
        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                null,
                cpf,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getAnaliseId()).isNull();
    }

    @Test
    @DisplayName("Deve preservar analiseId diferente")
    void devePreservarAnaliseIdDiferente() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                outroAnaliseId,
                cpf,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(outroAnaliseId);
        assertThat(dto.getAnaliseId()).isNotEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve preservar cpf diferente")
    void devePreservarCpfDiferente() {
        // Arrange
        String outroCpf = "98765432100";

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                outroCpf,
                ip,
                deviceId
        );

        // Assert
        assertThat(dto.getCpf()).isEqualTo(outroCpf);
        assertThat(dto.getCpf()).isNotEqualTo(cpf);
    }

    @Test
    @DisplayName("Deve preservar ip diferente")
    void devePreservarIpDiferente() {
        // Arrange
        String outroIp = "10.0.0.1";

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                outroIp,
                deviceId
        );

        // Assert
        assertThat(dto.getIp()).isEqualTo(outroIp);
        assertThat(dto.getIp()).isNotEqualTo(ip);
    }

    @Test
    @DisplayName("Deve preservar deviceId diferente")
    void devePreservarDeviceIdDiferente() {
        // Arrange
        UUID outroDeviceId = UUID.randomUUID();

        // Act
        ComandoAnaliseRiscoListaDto dto = new ComandoAnaliseRiscoListaDto(
                analiseId,
                cpf,
                ip,
                outroDeviceId
        );

        // Assert
        assertThat(dto.getDeviceId()).isEqualTo(outroDeviceId);
        assertThat(dto.getDeviceId()).isNotEqualTo(deviceId);
    }
}
