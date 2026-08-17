package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("TipoAcaoEnum - Testes Unitários")
class TipoAcaoEnumTest {

    @Test
    @DisplayName("Deve conter valor SOMAR")
    void deveConterValorSomar() {
        // Assert
        assertThat(TipoAcaoEnum.SOMAR).isNotNull();
        assertThat(TipoAcaoEnum.SOMAR.name()).isEqualTo("SOMAR");
    }

    @Test
    @DisplayName("Deve conter valor SUBTRAIR")
    void deveConterValorSubtrair() {
        // Assert
        assertThat(TipoAcaoEnum.SUBTRAIR).isNotNull();
        assertThat(TipoAcaoEnum.SUBTRAIR.name()).isEqualTo("SUBTRAIR");
    }

    @Test
    @DisplayName("Deve ter dois valores")
    void deveTermDoisValores() {
        // Act
        TipoAcaoEnum[] valores = TipoAcaoEnum.values();

        // Assert
        assertThat(valores).hasSize(2);
    }

    @Test
    @DisplayName("Deve converter string 'SOMAR' para enum")
    void deveConverterStringSomarParaEnum() {
        // Act
        TipoAcaoEnum resultado = TipoAcaoEnum.valueOf("SOMAR");

        // Assert
        assertThat(resultado).isEqualTo(TipoAcaoEnum.SOMAR);
    }

    @Test
    @DisplayName("Deve converter string 'SUBTRAIR' para enum")
    void deveConverterStringSubtrairParaEnum() {
        // Act
        TipoAcaoEnum resultado = TipoAcaoEnum.valueOf("SUBTRAIR");

        // Assert
        assertThat(resultado).isEqualTo(TipoAcaoEnum.SUBTRAIR);
    }

    @Test
    @DisplayName("Deve lançar exceção para string inválida")
    void deveLancarExcecaoParaStringInvalida() {
        // Act & Assert
        assertThatThrownBy(() -> TipoAcaoEnum.valueOf("INVALIDO"))
        .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve ser sensível a case")
    void deveSerSensivelACase() {
        // Act & Assert
        assertThatThrownBy(() -> TipoAcaoEnum.valueOf("somar"))
        .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve conter todos os valores na iteração")
    void deveConterTodosOsValoresNaIteracao() {
        // Act
        int contador = 0;
        for (TipoAcaoEnum valor : TipoAcaoEnum.values()) {
            contador++;
        }

        // Assert
        assertThat(contador).isEqualTo(2);
    }

    @Test
    @DisplayName("Deve ser singleton SOMAR sempre igual")
    void deveSingletonSomarSempreigual() {
        // Act
        TipoAcaoEnum ref1 = TipoAcaoEnum.SOMAR;
        TipoAcaoEnum ref2 = TipoAcaoEnum.SOMAR;

        // Assert
        assertThat(ref1).isSameAs(ref2);
    }

    @Test
    @DisplayName("Deve ser singleton SUBTRAIR sempre igual")
    void deveSingletonSubtrairSempreigual() {
        // Act
        TipoAcaoEnum ref1 = TipoAcaoEnum.SUBTRAIR;
        TipoAcaoEnum ref2 = TipoAcaoEnum.SUBTRAIR;

        // Assert
        assertThat(ref1).isSameAs(ref2);
    }

    @Test
    @DisplayName("Deve ser valores distintos")
    void deveSerValoresDistintos() {
        // Assert
        assertThat(TipoAcaoEnum.SOMAR).isNotEqualTo(TipoAcaoEnum.SUBTRAIR);
    }
}
