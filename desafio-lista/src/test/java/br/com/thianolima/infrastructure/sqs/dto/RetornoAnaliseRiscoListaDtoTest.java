package br.com.thianolima.infrastructure.sqs.dto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RetornoAnaliseRiscoListaDto - Testes Unitários")
class RetornoAnaliseRiscoListaDtoTest {

    private UUID analiseId;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        emListaPermissiva = true;
        emListaRestritiva = false;
    }

    @Test
    @DisplayName("Deve criar RetornoAnaliseRiscoListaDto com sucesso")
    void deveCriarRetornoAnaliseRiscoListaDtoComSucesso() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getAnaliseId()).isEqualTo(analiseId);
        assertThat(dto.getEmListaPermissiva()).isEqualTo(emListaPermissiva);
        assertThat(dto.getEmListaRestritiva()).isEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve acessar analiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        UUID idObtido = dto.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar emListaPermissiva via getter")
    void deveAcessarEmListaPermissivaViaGetter() {
        // Arrange
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        Boolean resultadoObtido = dto.getEmListaPermissiva();

        // Assert
        assertThat(resultadoObtido).isEqualTo(emListaPermissiva);
    }

    @Test
    @DisplayName("Deve acessar emListaRestritiva via getter")
    void deveAcessarEmListaRestritivaViaGetter() {
        // Arrange
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        Boolean resultadoObtido = dto.getEmListaRestritiva();

        // Assert
        assertThat(resultadoObtido).isEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve trabalhar com emListaPermissiva true e emListaRestritiva false")
    void deveTrabalharComEmListaPermissivaTrueEEmListaRestritivaFalse() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                true,
                false
        );

        // Assert
        assertThat(dto.getEmListaPermissiva()).isTrue();
        assertThat(dto.getEmListaRestritiva()).isFalse();
    }

    @Test
    @DisplayName("Deve trabalhar com emListaPermissiva false e emListaRestritiva true")
    void deveTrabalharComEmListaPermissivaFalseEEmListaRestritivaTrue() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                false,
                true
        );

        // Assert
        assertThat(dto.getEmListaPermissiva()).isFalse();
        assertThat(dto.getEmListaRestritiva()).isTrue();
    }

    @Test
    @DisplayName("Deve trabalhar com ambas as listas false")
    void deveTrabalharComAmbasAsListasFalse() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                false,
                false
        );

        // Assert
        assertThat(dto.getEmListaPermissiva()).isFalse();
        assertThat(dto.getEmListaRestritiva()).isFalse();
    }

    @Test
    @DisplayName("Deve trabalhar com ambas as listas true")
    void deveTrabalharComAmbasAsListasTrue() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                true,
                true
        );

        // Assert
        assertThat(dto.getEmListaPermissiva()).isTrue();
        assertThat(dto.getEmListaRestritiva()).isTrue();
    }

    @Test
    @DisplayName("Deve permitir emListaPermissiva null")
    void devePermitirEmListaPermissivaNula() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                null,
                emListaRestritiva
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getEmListaPermissiva()).isNull();
    }

    @Test
    @DisplayName("Deve permitir emListaRestritiva null")
    void devePermitirEmListaRestritivaNula() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                null
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getEmListaRestritiva()).isNull();
    }

    @Test
    @DisplayName("Deve permitir ambas as listas null")
    void devePermitirAmbasAsListasNulas() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                null,
                null
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.getEmListaPermissiva()).isNull();
        assertThat(dto.getEmListaRestritiva()).isNull();
    }

    @Test
    @DisplayName("Deve permitir analiseId null")
    void devePermitirAnaliseIdNull() {
        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                null,
                emListaPermissiva,
                emListaRestritiva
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
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                outroAnaliseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(outroAnaliseId);
        assertThat(dto.getAnaliseId()).isNotEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve preservar emListaPermissiva diferente")
    void devePreservarEmListaPermissivaDiferente() {
        // Arrange
        Boolean outroValor = false;

        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                outroValor,
                emListaRestritiva
        );

        // Assert
        assertThat(dto.getEmListaPermissiva()).isEqualTo(outroValor);
        assertThat(dto.getEmListaPermissiva()).isNotEqualTo(emListaPermissiva);
    }

    @Test
    @DisplayName("Deve preservar emListaRestritiva diferente")
    void devePreservarEmListaRestritivaDiferente() {
        // Arrange
        Boolean outroValor = true;

        // Act
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                outroValor
        );

        // Assert
        assertThat(dto.getEmListaRestritiva()).isEqualTo(outroValor);
        assertThat(dto.getEmListaRestritiva()).isNotEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        UUID outroAnaliseId = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoListaDto dto1 = new RetornoAnaliseRiscoListaDto(
                analiseId,
                true,
                false
        );
        RetornoAnaliseRiscoListaDto dto2 = new RetornoAnaliseRiscoListaDto(
                outroAnaliseId,
                false,
                true
        );

        // Assert
        assertThat(dto1.getAnaliseId()).isNotEqualTo(dto2.getAnaliseId());
        assertThat(dto1.getEmListaPermissiva()).isNotEqualTo(dto2.getEmListaPermissiva());
        assertThat(dto1.getEmListaRestritiva()).isNotEqualTo(dto2.getEmListaRestritiva());
    }

    @Test
    @DisplayName("Deve criar múltiplas instâncias com valores distintos")
    void deveCriarMultiplasInstanciasComValoresDistintos() {
        // Arrange
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        UUID id3 = UUID.randomUUID();

        // Act
        RetornoAnaliseRiscoListaDto dto1 = new RetornoAnaliseRiscoListaDto(id1, true, false);
        RetornoAnaliseRiscoListaDto dto2 = new RetornoAnaliseRiscoListaDto(id2, false, true);
        RetornoAnaliseRiscoListaDto dto3 = new RetornoAnaliseRiscoListaDto(id3, true, true);

        // Assert
        assertThat(dto1.getAnaliseId()).isEqualTo(id1);
        assertThat(dto2.getAnaliseId()).isEqualTo(id2);
        assertThat(dto3.getAnaliseId()).isEqualTo(id3);

        assertThat(dto1.getEmListaPermissiva()).isTrue();
        assertThat(dto2.getEmListaPermissiva()).isFalse();
        assertThat(dto3.getEmListaPermissiva()).isTrue();

        assertThat(dto1.getEmListaRestritiva()).isFalse();
        assertThat(dto2.getEmListaRestritiva()).isTrue();
        assertThat(dto3.getEmListaRestritiva()).isTrue();
    }

    @Test
    @DisplayName("Deve permanecer inalterado após acesso aos getters")
    void devePermanecerInalteradoAposAcessoAosGetters() {
        // Arrange
        RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                analiseId,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        UUID id1 = dto.getAnaliseId();
        Boolean perm1 = dto.getEmListaPermissiva();
        Boolean rest1 = dto.getEmListaRestritiva();

        UUID id2 = dto.getAnaliseId();
        Boolean perm2 = dto.getEmListaPermissiva();
        Boolean rest2 = dto.getEmListaRestritiva();

        // Assert
        assertThat(id1).isEqualTo(id2);
        assertThat(perm1).isEqualTo(perm2);
        assertThat(rest1).isEqualTo(rest2);
    }

    @Test
    @DisplayName("Deve trabalhar com todas as combinações de valores booleanos")
    void deveTrabalharComTodasAsCombinacoesDePossiveisValoresBooleanos() {
        // Arrange
        Boolean[] valores = {true, false, null};
        int contador = 0;

        for (Boolean valPermissiva : valores) {
            for (Boolean valRestritiva : valores) {
                // Act
                RetornoAnaliseRiscoListaDto dto = new RetornoAnaliseRiscoListaDto(
                        analiseId,
                        valPermissiva,
                        valRestritiva
                );

                // Assert
                assertThat(dto).isNotNull();
                assertThat(dto.getEmListaPermissiva()).isEqualTo(valPermissiva);
                assertThat(dto.getEmListaRestritiva()).isEqualTo(valRestritiva);
                contador++;
            }
        }

        assertThat(contador).isEqualTo(9);
    }
}
