package br.com.thianolima.infrastructure.sqs.dto;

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
        pontos = 500;
        classificaoRisco = ClassificaoRiscoEnum.MEDIO;
    }

    @Test
    @DisplayName("Deve criar DTO com construtor")
    void deveCriarDtoComConstrutor() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, classificaoRisco);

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
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, classificaoRisco);

        // Act
        UUID idObtido = dto.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar pontos via getter")
    void deveAcessarPontosViaGetter() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, classificaoRisco);

        // Act
        Integer pontosObtidos = dto.getPontos();

        // Assert
        assertThat(pontosObtidos).isEqualTo(pontos);
    }

    @Test
    @DisplayName("Deve acessar classificaoRisco via getter")
    void deveAcessarClassificaoRiscoViaGetter() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, classificaoRisco);

        // Act
        ClassificaoRiscoEnum classificacaoObtida = dto.getClassificaoRisco();

        // Assert
        assertThat(classificacaoObtida).isEqualTo(classificaoRisco);
    }

    @Test
    @DisplayName("Deve permitir analiseId null")
    void devePermitirAnaliseIdNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(null, pontos, classificaoRisco);

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getAnaliseId()).isNull();
    }

    @Test
    @DisplayName("Deve permitir pontos null")
    void devePermitirPontosNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, null, classificaoRisco);

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getPontos()).isNull();
    }

    @Test
    @DisplayName("Deve permitir classificaoRisco null")
    void devePermitirClassificaoRiscoNull() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, null);

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getClassificaoRisco()).isNull();
    }

    @Test
    @DisplayName("Deve trabalhar com pontos zero")
    void deveTrabalharComPontosZero() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, 0, ClassificaoRiscoEnum.BAIXO);

        // Assert
        assertThat(dto.getPontos()).isEqualTo(0);
        assertThat(dto.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.BAIXO);
    }

    @Test
    @DisplayName("Deve trabalhar com pontos altos")
    void deveTrabalharComPontosAltos() {
        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, Integer.MAX_VALUE, ClassificaoRiscoEnum.ALTO);

        // Assert
        assertThat(dto.getPontos()).isEqualTo(Integer.MAX_VALUE);
        assertThat(dto.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.ALTO);
    }

    @Test
    @DisplayName("Deve trabalhar com todas as classificações")
    void deveTrabalharComTodasAsClassificacoes() {
        // Arrange & Act
        RetornoAnaliseRiscoMotorDto dtoBaixo = new RetornoAnaliseRiscoMotorDto(analiseId, 100, ClassificaoRiscoEnum.BAIXO);
        RetornoAnaliseRiscoMotorDto dtoMedio = new RetornoAnaliseRiscoMotorDto(analiseId, 500, ClassificaoRiscoEnum.MEDIO);
        RetornoAnaliseRiscoMotorDto dtoAlto = new RetornoAnaliseRiscoMotorDto(analiseId, 800, ClassificaoRiscoEnum.ALTO);

        // Assert
        assertThat(dtoBaixo.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.BAIXO);
        assertThat(dtoMedio.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.MEDIO);
        assertThat(dtoAlto.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.ALTO);
    }

    @Test
    @DisplayName("Deve preservar analiseId diferente")
    void devePreservarAnaliseIdDiferente() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(outroAnaliseId, pontos, classificaoRisco);

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(outroAnaliseId);
        assertThat(dto.getAnaliseId()).isNotEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve preservar pontos diferente")
    void devePreservarPontosDiferente() {
        // Arrange
        Integer outrosPontos = 999;

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, outrosPontos, classificaoRisco);

        // Assert
        assertThat(dto.getPontos()).isEqualTo(outrosPontos);
        assertThat(dto.getPontos()).isNotEqualTo(pontos);
    }

    @Test
    @DisplayName("Deve preservar classificaoRisco diferente")
    void devePreservarClassificaoRiscoDiferente() {
        // Arrange
        ClassificaoRiscoEnum outraClassificacao = ClassificaoRiscoEnum.ALTO;

        // Act
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, outraClassificacao);

        // Assert
        assertThat(dto.getClassificaoRisco()).isEqualTo(outraClassificacao);
        assertThat(dto.getClassificaoRisco()).isNotEqualTo(classificaoRisco);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoMotorDto dto1 = new RetornoAnaliseRiscoMotorDto(analiseId, 100, ClassificaoRiscoEnum.BAIXO);
        RetornoAnaliseRiscoMotorDto dto2 = new RetornoAnaliseRiscoMotorDto(outroAnaliseId, 800, ClassificaoRiscoEnum.ALTO);

        // Assert
        assertThat(dto1.getAnaliseId()).isNotEqualTo(dto2.getAnaliseId());
        assertThat(dto1.getPontos()).isNotEqualTo(dto2.getPontos());
        assertThat(dto1.getClassificaoRisco()).isNotEqualTo(dto2.getClassificaoRisco());
    }

    @Test
    @DisplayName("Deve criar múltiplas instâncias com valores distintos")
    void deveCriarMultiplasInstanciasComValoresDistintos() {
        // Arrange
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        UUID id3 = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoMotorDto dto1 = new RetornoAnaliseRiscoMotorDto(id1, 100, ClassificaoRiscoEnum.BAIXO);
        RetornoAnaliseRiscoMotorDto dto2 = new RetornoAnaliseRiscoMotorDto(id2, 500, ClassificaoRiscoEnum.MEDIO);
        RetornoAnaliseRiscoMotorDto dto3 = new RetornoAnaliseRiscoMotorDto(id3, 800, ClassificaoRiscoEnum.ALTO);

        // Assert
        assertThat(dto1.getAnaliseId()).isEqualTo(id1);
        assertThat(dto2.getAnaliseId()).isEqualTo(id2);
        assertThat(dto3.getAnaliseId()).isEqualTo(id3);

        assertThat(dto1.getPontos()).isEqualTo(100);
        assertThat(dto2.getPontos()).isEqualTo(500);
        assertThat(dto3.getPontos()).isEqualTo(800);

        assertThat(dto1.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.BAIXO);
        assertThat(dto2.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.MEDIO);
        assertThat(dto3.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.ALTO);
    }

    @Test
    @DisplayName("Deve permanecer inalterado após acesso aos getters")
    void devePermanecerInalteradoAposAcessoAosGetters() {
        // Arrange
        RetornoAnaliseRiscoMotorDto dto = new RetornoAnaliseRiscoMotorDto(analiseId, pontos, classificaoRisco);

        // Act
        UUID id1 = dto.getAnaliseId();
        Integer pontos1 = dto.getPontos();
        ClassificaoRiscoEnum classificacao1 = dto.getClassificaoRisco();

        UUID id2 = dto.getAnaliseId();
        Integer pontos2 = dto.getPontos();
        ClassificaoRiscoEnum classificacao2 = dto.getClassificaoRisco();

        // Assert
        assertThat(id1).isEqualTo(id2);
        assertThat(pontos1).isEqualTo(pontos2);
        assertThat(classificacao1).isEqualTo(classificacao2);
    }
}
