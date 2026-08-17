package br.com.thianolima.core.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RegraDuplicadaException - Testes Unitários")
class RegraDuplicadaExceptionTest {

    @Test
    @DisplayName("Deve criar exceção com mensagem")
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "Regra duplicada";

        // Act
        RegraDuplicadaException excecao = new RegraDuplicadaException(mensagem);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve ser instância de RuntimeException")
    void deveSerInstanciaDeRuntimeException() {
        // Arrange
        RegraDuplicadaException excecao = new RegraDuplicadaException("Erro");

        // Assert
        assertThat(excecao).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Deve ser lançável como RuntimeException")
    void deveSerLancavelComoRuntimeException() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraDuplicadaException("Já existe regra");
        })
        .isInstanceOf(RuntimeException.class)
        .isInstanceOf(RegraDuplicadaException.class)
        .hasMessage("Já existe regra");
    }

    @Test
    @DisplayName("Deve permitir mensagem null")
    void devePermitirMensagemNula() {
        // Act
        RegraDuplicadaException excecao = new RegraDuplicadaException(null);

        // Assert
        assertThat(excecao).isNotNull();
        assertThat(excecao.getMessage()).isNull();
    }

    @Test
    @DisplayName("Deve manter mensagem após lançamento")
    void deveMantterMensagemAposLancamento() {
        // Arrange
        String mensagem = "Regra com código já existe";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new RegraDuplicadaException(mensagem);
        })
        .hasMessage(mensagem);
    }

    @Test
    @DisplayName("Deve permitir diferentes mensagens")
    void devePermitirDiferentesMensagens() {
        // Arrange
        String msg1 = "Duplicada 1";
        String msg2 = "Duplicada 2";

        // Act
        RegraDuplicadaException exc1 = new RegraDuplicadaException(msg1);
        RegraDuplicadaException exc2 = new RegraDuplicadaException(msg2);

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
        RegraDuplicadaException capturada = null;

        // Act
        try {
            throw new RegraDuplicadaException(mensagem);
        } catch (RegraDuplicadaException e) {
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
        RegraDuplicadaException excecao = new RegraDuplicadaException("Teste");

        // Assert
        assertThat(excecao.getStackTrace()).isNotEmpty();
    }
}
