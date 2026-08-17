package br.com.thianolima.core.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RegraNaoEncontradaException - Testes Unitários")
class RegraNaoEncontradaExceptionTest {

    @Test
    @DisplayName("Deve criar exceção com mensagem")
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Regra não encontrada";

        // Act
        RegraNaoEncontradaException excecao = new RegraNaoEncontradaException(mensagem);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve ser instância de RuntimeException")
    void deveSerInstanciaDeRuntimeException() {
        // Arrange
        RegraNaoEncontradaException excecao = new RegraNaoEncontradaException("Erro");

        // Assert
        assertThat(excecao).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Deve ser lançável como RuntimeException")
    void deveSerLancavelComoRuntimeException() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraNaoEncontradaException("ID não encontrado");
        })
        .isInstanceOf(RuntimeException.class)
        .isInstanceOf(RegraNaoEncontradaException.class)
        .hasMessage("ID não encontrado");
    }

    @Test
    @DisplayName("Deve permitir mensagem null")
    void devePermitirMensagemNula() {
        // Act
        RegraNaoEncontradaException excecao = new RegraNaoEncontradaException(null);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isNull();
    }

    @Test
    @DisplayName("Deve manter mensagem após lançamento")
    void deveMantterMensagemAposLancamento() {
        // Arrange
        String mensagem = "Nenhuma regra com ID 123";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraNaoEncontradaException(mensagem);
        })
        .hasMessage(mensagem);
    }

    @Test
    @DisplayName("Deve permitir diferentes mensagens")
    void devePermitirDiferentesMensagens() {
        // Arrange
        String msg1 = "Não encontrada 1";
        String msg2 = "Não encontrada 2";

        // Act
        RegraNaoEncontradaException exc1 = new RegraNaoEncontradaException(msg1);
        RegraNaoEncontradaException exc2 = new RegraNaoEncontradaException(msg2);

        // Assert
        assertThat(exc1.getMessage()).isNotEqualTo(exc2.getMessage());
        assertThat(exc1.getMessage()).isEqualTo(msg1);
        assertThat(exc2.getMessage()).isEqualTo(msg2);
    }

    @Test
    @DisplayName("Deve capturar exceção em try-catch")
    void deveCapturarExcecaoEmTryCatch() {
        // Arrange
        String mensagem = "Erro capturado";
        RegraNaoEncontradaException capturada = null;

        // Act
        try {
            throw new RegraNaoEncontradaException(mensagem);
        } catch (RegraNaoEncontradaException e) {
            capturada = e;
        }

        // Assert
        assertThat(capturada).isNotNull();
        assertThat(capturada.getMessage()).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve ter stack trace disponível")
    void deveSerStacktraceDisponivel() {
        // Act
        RegraNaoEncontradaException excecao = new RegraNaoEncontradaException("Teste");

        // Assert
        assertThat(excecao.getStackTrace()).isNotEmpty();
    }
}
