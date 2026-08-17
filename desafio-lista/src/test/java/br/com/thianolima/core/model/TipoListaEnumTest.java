package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("TipoListaEnum - Testes Unitários")
class TipoListaEnumTest {

    @Test
    @DisplayName("Deve conter valor PERMISSIVA")
    void deveConterValorPermissiva() {
        // Assert
        assertThat(TipoListaEnum.PERMISSIVA).isNotNull();
        assertThat(TipoListaEnum.PERMISSIVA.name()).isEqualTo("PERMISSIVA");
    }

    @Test
    @DisplayName("Deve conter valor RESTRITIVA")
    void deveConterValorRestritiva() {
        // Assert
        assertThat(TipoListaEnum.RESTRITIVA).isNotNull();
        assertThat(TipoListaEnum.RESTRITIVA.name()).isEqualTo("RESTRITIVA");
    }

    @Test
    @DisplayName("Deve ter 2 valores")
    void deveterDoisValores() {
        // Assert
        assertThat(TipoListaEnum.values()).hasSize(2);
    }

    @Test
    @DisplayName("Deve converter string para enum PERMISSIVA")
    void deveConverterStringParaEnumPermissiva() {
        // Act
        TipoListaEnum resultado = TipoListaEnum.valueOf("PERMISSIVA");

        // Assert
        assertThat(resultado).isEqualTo(TipoListaEnum.PERMISSIVA);
    }

    @Test
    @DisplayName("Deve converter string para enum RESTRITIVA")
    void deveConverterStringParaEnumRestritiva() {
        // Act
        TipoListaEnum resultado = TipoListaEnum.valueOf("RESTRITIVA");

        // Assert
        assertThat(resultado).isEqualTo(TipoListaEnum.RESTRITIVA);
    }

    @Test
    @DisplayName("Deve lançar exceção para string inválida")
    void deveLancarExcecaoParaStringInvalida() {
        // Act & Assert
        assertThatThrownBy(() -> TipoListaEnum.valueOf("INVALIDO"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve ser sensível a case")
    void deveSerSensivelACase() {
        // Act & Assert
        assertThatThrownBy(() -> TipoListaEnum.valueOf("permissiva"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Deve conter todos os valores na iteração")
    void deveConterTodosOsValoresNaIteracao() {
        // Arrange
        TipoListaEnum[] valores = TipoListaEnum.values();

        // Assert
        assertThat(valores).contains(
                TipoListaEnum.PERMISSIVA,
                TipoListaEnum.RESTRITIVA
        );
    }

    @Test
    @DisplayName("Deve ser singleton - PERMISSIVA sempre igual")
    void deveSingletonPermissivaSempreigual() {
        // Act
        TipoListaEnum perm1 = TipoListaEnum.PERMISSIVA;
        TipoListaEnum perm2 = TipoListaEnum.PERMISSIVA;

        // Assert
        assertThat(perm1).isSameAs(perm2);
    }

    @Test
    @DisplayName("Deve ser singleton - RESTRITIVA sempre igual")
    void deveSingletonRestritivaSempreigual() {
        // Act
        TipoListaEnum rest1 = TipoListaEnum.RESTRITIVA;
        TipoListaEnum rest2 = TipoListaEnum.RESTRITIVA;

        // Assert
        assertThat(rest1).isSameAs(rest2);
    }

    @Test
    @DisplayName("Deve ser valores distintos")
    void deveSerValoresDistintos() {
        // Act & Assert
        assertThat(TipoListaEnum.PERMISSIVA).isNotEqualTo(TipoListaEnum.RESTRITIVA);
    }
}
