package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("TipoTransacaoEnum - Testes Unitários")
class TipoTransacaoEnumTest {

    @Test
    @DisplayName("Deve conter valor PIX")
    void deveConterValorPix() {
        // Assert
        assertThat(TipoTransacaoEnum.PIX).isNotNull();
        assertThat(TipoTransacaoEnum.PIX.name()).isEqualTo("PIX");
    }

    @Test
    @DisplayName("Deve conter valor TED")
    void deveConterValorTed() {
        // Assert
        assertThat(TipoTransacaoEnum.TED).isNotNull();
        assertThat(TipoTransacaoEnum.TED.name()).isEqualTo("TED");
    }

    @Test
    @DisplayName("Deve conter valor CARTAO")
    void deveConterValorCartao() {
        // Assert
        assertThat(TipoTransacaoEnum.CARTAO).isNotNull();
        assertThat(TipoTransacaoEnum.CARTAO.name()).isEqualTo("CARTAO");
    }

    @Test
    @DisplayName("Deve conter valor TODOS")
    void deveConterValorTodos() {
        // Assert
        assertThat(TipoTransacaoEnum.TODOS).isNotNull();
        assertThat(TipoTransacaoEnum.TODOS.name()).isEqualTo("TODOS");
    }

    @Test
    @DisplayName("Deve ter 4 valores")
    void deveTermQuatroValores() {
        // Assert
        assertThat(TipoTransacaoEnum.values()).hasSize(4);
    }

    @Test
    @DisplayName("Deve converter string para enum PIX")
    void deveConverterStringParaEnumPix() {
        // Act
        TipoTransacaoEnum resultado = TipoTransacaoEnum.valueOf("PIX");

        // Assert
        assertThat(resultado).isEqualTo(TipoTransacaoEnum.PIX);
    }

    @Test
    @DisplayName("Deve converter string para enum TED")
    void deveConverterStringParaEnumTed() {
        // Act
        TipoTransacaoEnum resultado = TipoTransacaoEnum.valueOf("TED");

        // Assert
        assertThat(resultado).isEqualTo(TipoTransacaoEnum.TED);
    }

    @Test
    @DisplayName("Deve converter string para enum CARTAO")
    void deveConverterStringParaEnumCartao() {
        // Act
        TipoTransacaoEnum resultado = TipoTransacaoEnum.valueOf("CARTAO");

        // Assert
        assertThat(resultado).isEqualTo(TipoTransacaoEnum.CARTAO);
    }

    @Test
    @DisplayName("Deve converter string para enum TODOS")
    void deveConverterStringParaEnumTodos() {
        // Act
        TipoTransacaoEnum resultado = TipoTransacaoEnum.valueOf("TODOS");

        // Assert
        assertThat(resultado).isEqualTo(TipoTransacaoEnum.TODOS);
    }

    @Test
    @DisplayName("Deve lançar exceção para string inválida")
    void deveLancarExcecaoParaStringInvalida() {
        // Act & Assert
        assertThatThrownBy(() -> TipoTransacaoEnum.valueOf("INVALIDO"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve ser sensível a case")
    void deveSerSensivelACase() {
        // Act & Assert
        assertThatThrownBy(() -> TipoTransacaoEnum.valueOf("pix"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve conter todos os valores na iteração")
    void deveConterTodosOsValoresNaIteracao() {
        // Arrange
        TipoTransacaoEnum[] valores = TipoTransacaoEnum.values();

        // Assert
        assertThat(valores).contains(
                TipoTransacaoEnum.PIX,
                TipoTransacaoEnum.TED,
                TipoTransacaoEnum.CARTAO,
                TipoTransacaoEnum.TODOS
        );
    }

    @Test
    @DisplayName("Deve ser singleton - PIX sempre igual")
    void deveSincertonPixSempreigual() {
        // Act
        TipoTransacaoEnum pix1 = TipoTransacaoEnum.PIX;
        TipoTransacaoEnum pix2 = TipoTransacaoEnum.PIX;

        // Assert
        assertThat(pix1).isSameAs(pix2);
    }

    @Test
    @DisplayName("Deve ser singleton - TED sempre igual")
    void deveSingletonTedSempreigual() {
        // Act
        TipoTransacaoEnum ted1 = TipoTransacaoEnum.TED;
        TipoTransacaoEnum ted2 = TipoTransacaoEnum.TED;

        // Assert
        assertThat(ted1).isSameAs(ted2);
    }
}
