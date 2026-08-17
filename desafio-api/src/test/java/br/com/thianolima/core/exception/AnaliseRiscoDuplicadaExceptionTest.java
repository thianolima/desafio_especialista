package br.com.thianolima.core.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AnaliseRiscoDuplicadaExceptionTest {

    @Test
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Análise de risco duplicada";

        // Act
        AnaliseRiscoDuplicadaException exception = new AnaliseRiscoDuplicadaException(mensagem);

        // Assert
        assertThat(exception).isNotNull();
        assertThat(exception).isInstanceOf(RuntimeException.class);
        assertThat(exception.getMessage()).isEqualTo(mensagem);
    }

    @Test
    void deveLancarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Análise para este CPF já existe";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new AnaliseRiscoDuplicadaException(mensagem);
        })
                .isInstanceOf(AnaliseRiscoDuplicadaException.class)
                .hasMessage(mensagem);
    }

    @Test
    void deveExtendeRuntimeException() {
        // Arrange
        String mensagem = "Teste de herança";

        // Act
        AnaliseRiscoDuplicadaException exception = new AnaliseRiscoDuplicadaException(mensagem);

        // Assert
        assertThat(exception).isInstanceOf(RuntimeException.class);
    }

    @Test
    void deveTerMensagemConsistente() {
        // Arrange
        String mensagem = "Análise de risco para CPF 12345678900 já existe";

        // Act
        AnaliseRiscoDuplicadaException exception = new AnaliseRiscoDuplicadaException(mensagem);

        // Assert
        assertThat(exception.getMessage()).contains("já existe");
        assertThat(exception.getMessage()).contains("12345678900");
    }

    @Test
    void deveSerCapazDeSerCatchada() {
        // Arrange
        String mensagem = "CPF duplicado no sistema";
        Exception capturada = null;

        // Act
        try {
            throw new AnaliseRiscoDuplicadaException(mensagem);
        } catch (AnaliseRiscoDuplicadaException e) {
            capturada = e;
        }

        // Assert
        assertThat(capturada).isNotNull();
        assertThat(capturada.getMessage()).isEqualTo(mensagem);
    }

    @Test
    void deveSerCapazDeSerCatchadaComoRuntimeException() {
        // Arrange
        String mensagem = "Análise duplicada";
        Exception capturada = null;

        // Act
        try {
            throw new AnaliseRiscoDuplicadaException(mensagem);
        } catch (RuntimeException e) {
            capturada = e;
        }

        // Assert
        assertThat(capturada).isNotNull();
        assertThat(capturada).isInstanceOf(AnaliseRiscoDuplicadaException.class);
    }

    @Test
    void deveDiferenciardoTipoDaOutraExcecao() {
        // Arrange
        AnaliseRiscoDuplicadaException excecaoDuplicada = new AnaliseRiscoDuplicadaException("Duplicada");
        AnaliseRiscoNaoEncontradaException excecaoNaoEncontrada = new AnaliseRiscoNaoEncontradaException("Não encontrada");

        // Act & Assert
        assertThat(excecaoDuplicada).isNotInstanceOf(AnaliseRiscoNaoEncontradaException.class);
        assertThat(excecaoNaoEncontrada).isNotInstanceOf(AnaliseRiscoDuplicadaException.class);
    }
}
