package br.com.thianolima.core.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RegraInvalidaException - Testes Unitários")
class RegraInvalidaExceptionTest {

    @Test
    @DisplayName("Deve criar exceção com mensagem")
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "A regra é inválida";

        // Act
        RegraInvalidaException excecao = new RegraInvalidaException(mensagem);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve ser instância de RuntimeException")
    void deveSerInstanciaDeRuntimeException() {
        // Arrange
        RegraInvalidaException excecao = new RegraInvalidaException("Erro");

        // Assert
        assertThat(excecao).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Deve ser lançável como RuntimeException")
    void deveSerLancavelComoRuntimeException() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraInvalidaException("Teste de lançamento");
        })
        .isInstanceOf(RuntimeException.class)
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("Teste de lançamento");
    }

    @Test
    @DisplayName("Deve permitir mensagem null")
    void devePermitirMensagemNula() {
        // Act
        RegraInvalidaException excecao = new RegraInvalidaException(null);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isNull();
    }

    @Test
    @DisplayName("Deve manter mensagem após lançamento")
    void deveMantterMensagemAposLancamento() {
        // Arrange
        String mensagem = "Regra não pode ser nula";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraInvalidaException(mensagem);
        })
        .hasMessage(mensagem);
    }

    @Test
    @DisplayName("Deve permitir diferentes mensagens")
    void devePermitirDiferentesMensagens() {
        // Arrange
        String msg1 = "Erro de validação 1";
        String msg2 = "Erro de validação 2";

        // Act
        RegraInvalidaException exc1 = new RegraInvalidaException(msg1);
        RegraInvalidaException exc2 = new RegraInvalidaException(msg2);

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
        RegraInvalidaException capturada = null;

        // Act
        try {
            throw new RegraInvalidaException(mensagem);
        } catch (RegraInvalidaException e) {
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
        RegraInvalidaException excecao = new RegraInvalidaException("Teste");

        // Assert
        assertThat(excecao.getStackTrace()).isNotEmpty();
    }
}
