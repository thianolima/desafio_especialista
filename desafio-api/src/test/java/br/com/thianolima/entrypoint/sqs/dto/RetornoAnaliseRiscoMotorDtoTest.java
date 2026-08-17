package br.com.thianolima.entrypoint.sqs.dto;

import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RetornoAnaliseRiscoMotorDto - Testes Unitários")
class RetornoAnaliseRiscoMotorDtoTest {

    private UUID analiseId;
    private Integer pontos;
    private ClassificaoRiscoEnum classificaoRisco;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        pontos = 850;
        classificaoRisco = ClassificaoRiscoEnum.ALTO;
    }

    @Test
    @DisplayName("Deve criar RetornoAnaliseRiscoMotorDto com sucesso")
    void deveCriarRetornoAnaliseRiscoMotorDtoComSucesso() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getAnaliseId()).isEqualTo(analiseId);
        assertThat(dto.getPontos()).isEqualTo(pontos);
        assertThat(dto.getClassificaoRisco()).isEqualTo(classificaoRisco);
    }

    @Test
    @DisplayName("Deve acessar analiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        // Act
        UUID idObtido = dto.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar pontos via getter")
    void deveAcessarPontosViaGetter() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        // Act
        Integer pontosObtidos = dto.getPontos();

        // Assert
        assertThat(pontosObtidos).isEqualTo(pontos);
    }

    @Test
    @DisplayName("Deve acessar classificaoRisco via getter")
    void deveAcessarClassificaoRiscoViaGetter() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        // Act
        ClassificaoRiscoEnum classificaoObtida = dto.getClassificaoRisco();

        // Assert
        assertThat(classificaoObtida).isEqualTo(classificaoRisco);
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes classificações de risco")
    void deveTrabalharComDiferentesClassificacoesDeRisco() {
        // Arrange
        ClassificaoRiscoEnum[] classificacoes = {
                ClassificaoRiscoEnum.BAIXO,
                ClassificaoRiscoEnum.MEDIO,
                ClassificaoRiscoEnum.ALTO
        };

        for (ClassificaoRiscoEnum classificacao : classificacoes) {
            // Act
            RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                    analiseId,
                    pontos,
                    classificacao
            );

            // Assert
            assertThat(dto.getClassificaoRisco()).isEqualTo(classificacao);
        }
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes valores de pontos")
    void deveTrabalharComDiferentesValoresDePontos() {
        // Arrange
        Integer[] valoresPontos = {0, 100, 500, 850, 1000};

        for (Integer valor : valoresPontos) {
            // Act
            RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                    analiseId,
                    valor,
                    classificaoRisco
            );

            // Assert
            assertThat(dto.getPontos()).isEqualTo(valor);
        }
    }

    @Test
    @DisplayName("Deve permitir pontos null")
    void devePermitirPontosNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                null,
                classificaoRisco
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getPontos()).isNull();
    }

    @Test
    @DisplayName("Deve permitir classificaoRisco null")
    void devePermitirClassificaoRiscoNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                null
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getClassificaoRisco()).isNull();
    }

    @Test
    @DisplayName("Deve permitir analiseId null")
    void devePermitirAnaliseIdNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                null,
                pontos,
                classificaoRisco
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
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                outroAnaliseId,
                pontos,
                classificaoRisco
        );

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(outroAnaliseId);
        assertThat(dto.getAnaliseId()).isNotEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve preservar pontos diferente")
    void devePreservarPontosDiferente() {
        // Arrange
        Integer outrosPontos = 450;

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                outrosPontos,
                classificaoRisco
        );

        // Assert
        assertThat(dto.getPontos()).isEqualTo(outrosPontos);
        assertThat(dto.getPontos()).isNotEqualTo(pontos);
    }

    @Test
    @DisplayName("Deve preservar classificaoRisco diferente")
    void devePreservarClassificaoRiscoDiferente() {
        // Arrange
        ClassificaoRiscoEnum outroRisco = ClassificaoRiscoEnum.BAIXO;

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                outroRisco
        );

        // Assert
        assertThat(dto.getClassificaoRisco()).isEqualTo(outroRisco);
        assertThat(dto.getClassificaoRisco()).isNotEqualTo(classificaoRisco);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoMotorDto dto1 = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                ClassificaoRiscoEnum.ALTO
        );
        RetornoAnaliseRiscoMotorDto dto2 = new RetornoAnaliseRiscoMotorDto(
                outroAnaliseId,
                100,
                ClassificaoRiscoEnum.BAIXO
        );

        // Assert
        assertThat(dto1.getAnaliseId()).isNotEqualTo(dto2.getAnaliseId());
        assertThat(dto1.getPontos()).isNotEqualTo(dto2.getPontos());
        assertThat(dto1.getClassificaoRisco()).isNotEqualTo(dto2.getClassificaoRisco());
    }

    @Test
    @DisplayName("Deve trabalhar com pontos negativos")
    void deveTrabalharComPontosNegativos() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                -50,
                classificaoRisco
        );

        // Assert
        assertThat(dto.getPontos()).isEqualTo(-50);
    }

    @Test
    @DisplayName("Deve trabalhar com valores grandes de pontos")
    void deveTrabalharComValoresgrandesDePontos() {
        // Arrange
        Integer grandeValor = Integer.MAX_VALUE;

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                grandeValor,
                classificaoRisco
        );

        // Assert
        assertThat(dto.getPontos()).isEqualTo(grandeValor);
    }

    @Test
    @DisplayName("Deve permanecer inalterado após acesso aos getters")
    void devePermanecerInalteradoAposAcessoAosGetters() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(
                analiseId,
                pontos,
                classificaoRisco
        );

        // Act
        UUID id1 = dto.getAnaliseId();
        Integer pts1 = dto.getPontos();
        ClassificaoRiscoEnum clf1 = dto.getClassificaoRisco();

        UUID id2 = dto.getAnaliseId();
        Integer pts2 = dto.getPontos();
        ClassificaoRiscoEnum clf2 = dto.getClassificaoRisco();

        // Assert
        assertThat(id1).isEqualTo(id2);
        assertThat(pts1).isEqualTo(pts2);
        assertThat(clf1).isEqualTo(clf2);
    }
}
