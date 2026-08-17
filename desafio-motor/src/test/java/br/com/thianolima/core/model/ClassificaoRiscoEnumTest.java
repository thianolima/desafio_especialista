package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ClassificaoRiscoEnum - Testes Unitários")
class ClassificaoRiscoEnumTest {

    @Test
    @DisplayName("Deve conter valor BAIXO")
    void deveConterValorBaixo() {
        // Assert
        assertThat(ClassificaoRiscoEnum.BAIXO).isNotNull();
    }

    @Test
    @DisplayName("Deve conter valor MEDIO")
    void deveConterValorMedio() {
        // Assert
        assertThat(ClassificaoRiscoEnum.MEDIO).isNotNull();
    }

    @Test
    @DisplayName("Deve conter valor ALTO")
    void deveConterValorAlto() {
        // Assert
        assertThat(ClassificaoRiscoEnum.ALTO).isNotNull();
    }

    @Test
    @DisplayName("Deve ter três valores")
    void deveTermTresValores() {
        // Act
        ClassificaoRiscoEnum[] valores = ClassificaoRiscoEnum.values();

        // Assert
        assertThat(valores).hasSize(3);
    }

    @Test
    @DisplayName("BAIXO deve aceitar score 0")
    void deveBaixoAceitarScore0() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.BAIXO.pertence(0);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("BAIXO deve aceitar score 200")
    void deveBaixoAceitarScore200() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.BAIXO.pertence(200);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("BAIXO deve aceitar score máximo 399")
    void deveBaixoAceitarScoreMaximo() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.BAIXO.pertence(399);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("BAIXO não deve aceitar score 400")
    void deveBaixoNaoAceitarScore400() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.BAIXO.pertence(400);

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("MEDIO deve aceitar score 400")
    void deveMedioAceitarScore400() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.MEDIO.pertence(400);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("MEDIO deve aceitar score 500")
    void deveMedioAceitarScore500() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.MEDIO.pertence(500);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("MEDIO deve aceitar score máximo 699")
    void deveMedioAceitarScoreMaximo() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.MEDIO.pertence(699);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("MEDIO não deve aceitar score 700")
    void deveMedioNaoAceitarScore700() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.MEDIO.pertence(700);

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("ALTO deve aceitar score 700")
    void deveAltoAceitarScore700() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.ALTO.pertence(700);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("ALTO deve aceitar score 1000")
    void deveAltoAceitarScore1000() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.ALTO.pertence(1000);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("ALTO deve aceitar score máximo Integer.MAX_VALUE")
    void deveAltoAceitarScoreMaxValue() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.ALTO.pertence(Integer.MAX_VALUE);

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("BAIXO não deve aceitar score negativo")
    void deveBaixoNaoAceitarScoreNegativo() {
        // Act
        boolean resultado = ClassificaoRiscoEnum.BAIXO.pertence(-1);

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("Deve converter string 'BAIXO' para enum")
    void deveConverterStringBaixoParaEnum() {
        // Act
        ClassificaoRiscoEnum resultado = ClassificaoRiscoEnum.valueOf("BAIXO");

        // Assert
        assertThat(resultado).isEqualTo(ClassificaoRiscoEnum.BAIXO);
    }

    @Test
    @DisplayName("Deve converter string 'MEDIO' para enum")
    void deveConverterStringMedioParaEnum() {
        // Act
        ClassificaoRiscoEnum resultado = ClassificaoRiscoEnum.valueOf("MEDIO");

        // Assert
        assertThat(resultado).isEqualTo(ClassificaoRiscoEnum.MEDIO);
    }

    @Test
    @DisplayName("Deve converter string 'ALTO' para enum")
    void deveConverterStringAltoParaEnum() {
        // Act
        ClassificaoRiscoEnum resultado = ClassificaoRiscoEnum.valueOf("ALTO");

        // Assert
        assertThat(resultado).isEqualTo(ClassificaoRiscoEnum.ALTO);
    }

    @Test
    @DisplayName("Deve ser singleton BAIXO sempre igual")
    void deveSingletonBaixoSempreigual() {
        // Act
        ClassificaoRiscoEnum ref1 = ClassificaoRiscoEnum.BAIXO;
        ClassificaoRiscoEnum ref2 = ClassificaoRiscoEnum.BAIXO;

        // Assert
        assertThat(ref1).isSameAs(ref2);
    }

    @Test
    @DisplayName("Deve ser valores distintos")
    void deveSerValoresDistintos() {
        // Assert
        assertThat(ClassificaoRiscoEnum.BAIXO).isNotEqualTo(ClassificaoRiscoEnum.MEDIO);
        assertThat(ClassificaoRiscoEnum.MEDIO).isNotEqualTo(ClassificaoRiscoEnum.ALTO);
        assertThat(ClassificaoRiscoEnum.BAIXO).isNotEqualTo(ClassificaoRiscoEnum.ALTO);
    }
}
