package br.com.thianolima.core.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AnaliseRiscoNaoEncontradaExceptionTest {

    @Test
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Análise de risco não encontrada";

        // Act
        AnaliseRiscoNaoEncontradaException exception = new AnaliseRiscoNaoEncontradaException(mensagem);

        // Assert
        assertThat(exception).isNotNull();
        assertThat(exception).isInstanceOf(RuntimeException.class);
        assertThat(exception.getMessage()).isEqualTo(mensagem);
    }

    @Test
    void deveLancarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Análise ID não encontrada";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new AnaliseRiscoNaoEncontradaException(mensagem);
        })
                .isInstanceOf(AnaliseRiscoNaoEncontradaException.class)
                .hasMessage(mensagem);
    }

    @Test
    void deveExtendeRuntimeException() {
        // Arrange
        String mensagem = "Teste de herança";

        // Act
        AnaliseRiscoNaoEncontradaException exception = new AnaliseRiscoNaoEncontradaException(mensagem);

        // Assert
        assertThat(exception).isInstanceOf(RuntimeException.class);
    }

    @Test
    void deveTerMensagemConsistente() {
        // Arrange
        String mensagem = "Análise de risco 12345 não encontrada";

        // Act
        AnaliseRiscoNaoEncontradaException exception = new AnaliseRiscoNaoEncontradaException(mensagem);

        // Assert
        assertThat(exception.getMessage()).contains("não encontrada");
        assertThat(exception.getMessage()).contains("12345");
    }

    @Test
    void deveSerCapazDeSerCatchada() {
        // Arrange
        String mensagem = "Erro de busca";
        Exception capturada = null;

        // Act
        try {
            throw new AnaliseRiscoNaoEncontradaException(mensagem);
        } catch (AnaliseRiscoNaoEncontradaException e) {
            capturada = e;
        }

        // Assert
        assertThat(capturada).isNotNull();
        assertThat(capturada.getMessage()).isEqualTo(mensagem);
    }

    @Test
    void deveSerCapazDeSerCatchadaComoRuntimeException() {
        // Arrange
        String mensagem = "Erro na consulta";
        Exception capturada = null;

        // Act
        try {
            throw new AnaliseRiscoNaoEncontradaException(mensagem);
        } catch (RuntimeException e) {
            capturada = e;
        }

        // Assert
        assertThat(capturada).isNotNull();
        assertThat(capturada).isInstanceOf(AnaliseRiscoNaoEncontradaException.class);
    }
}
