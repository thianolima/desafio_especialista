package br.com.thianolima.core.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ListaPermissivaRestritivaInvalidaException - Testes Unitários")
class ListaPermissivaRestritivaInvalidaExceptionTest {

    @Test
    @DisplayName("Deve criar exceção com mensagem")
    void deveCriarExcecaoComMensagem() {
        // Arrange
        String mensagem = "A composição do valor do campo ID esta incorreta.";

        // Act
        ListaPermissivaRestritivaInvalidaException exception = new ListaPermissivaRestritivaInvalidaException(mensagem);

        // Assert
        assertThat(exception).isNotNull();
        assertThat(exception.getMessage()).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve ser instância de RuntimeException")
    void deveSerInstanciaDeRuntimeException() {
        // Act
        ListaPermissivaRestritivaInvalidaException exception = new ListaPermissivaRestritivaInvalidaException("Erro");

        // Assert
        assertThat(exception).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Deve ser lançável como RuntimeException")
    void deveSerLancavelComoRuntimeException() {
        // Arrange
        String mensagem = "Teste de exceção";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new ListaPermissivaRestritivaInvalidaException(mensagem);
        }).isInstanceOf(RuntimeException.class)
         .hasMessage(mensagem);
    }

    @Test
    @DisplayName("Deve permitir mensagem null")
    void devePermitirMensagemNull() {
        // Act
        ListaPermissivaRestritivaInvalidaException exception = new ListaPermissivaRestritivaInvalidaException(null);

        // Assert
        assertThat(exception).isNotNull();
        assertThat(exception.getMessage()).isNull();
    }

    @Test
    @DisplayName("Deve manter mensagem após lançamento")
    void deveMantterMensagemAposLancamento() {
        // Arrange
        String mensagem = "Erro de validação";

        // Act & Assert
        assertThatThrownBy(() -> {
            throw new ListaPermissivaRestritivaInvalidaException(mensagem);
        }).hasMessage(mensagem)
         .hasNoCause();
    }

    @Test
    @DisplayName("Deve permitir diferentes mensagens")
    void devePermitirDiferentesMensagens() {
        // Arrange
        String[] mensagens = {
                "O tipo de transação não pode ser nulo.",
                "A condição da regra não podem ser nula.",
                "O ID da lista não pode ser nulo ou vazio.",
                "A composição do valor do campo ID esta incorreta."
        };

        for (String msg : mensagens) {
            // Act
            ListaPermissivaRestritivaInvalidaException exception = new ListaPermissivaRestritivaInvalidaException(msg);

            // Assert
            assertThat(exception.getMessage()).isEqualTo(msg);
        }
    }

    @Test
    @DisplayName("Deve capturar exceção em try-catch")
    void deveCapturarExcecaoEmTryCatch() {
        // Arrange
        String mensagem = "Erro capturado";
        boolean capturada = false;

        // Act
        try {
            throw new ListaPermissivaRestritivaInvalidaException(mensagem);
        } catch (ListaPermissivaRestritivaInvalidaException e) {
            capturada = true;
        }

        // Assert
        assertThat(capturada).isTrue();
    }

    @Test
    @DisplayName("Deve ser stacktrace disponível")
    void deveSerStacktraceDisponivel() {
        // Act
        ListaPermissivaRestritivaInvalidaException exception = new ListaPermissivaRestritivaInvalidaException("Teste");

        // Assert
        assertThat(exception.getStackTrace()).isNotEmpty();
    }
}
