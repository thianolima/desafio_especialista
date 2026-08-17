package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Condicao - Testes Unitários")
class CondicaoTest {

    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    @BeforeEach
    void setUp() {
        valorMinimo = new BigDecimal("100");
        valorMaximo = new BigDecimal("1000");
        emListaPermissiva = false;
        emListaRestritiva = false;
    }

    @Test
    @DisplayName("Deve criar condição com faixa de valor")
    void deveCriarCondicaoComFaixaDeValor() {
        // Act
        Condicao condicao = new Condicao(valorMinimo, valorMaximo, false, false);

        // Assert
        assertThat(condicao).isNotNull();
        assertThat(condicao.getValorMinimo()).isEqualTo(valorMinimo);
        assertThat(condicao.getValorMaximo()).isEqualTo(valorMaximo);
    }

    @Test
    @DisplayName("Deve criar condição com lista permissiva")
    void deveCriarCondicaoComListaPermissiva() {
        // Act
        Condicao condicao = new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false);

        // Assert
        assertThat(condicao.existeListaPermissiva()).isTrue();
        assertThat(condicao.existeListaRestritiva()).isFalse();
    }

    @Test
    @DisplayName("Deve criar condição com lista restritiva")
    void deveCriarCondicaoComListaRestritiva() {
        // Act
        Condicao condicao = new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, false, true);

        // Assert
        assertThat(condicao.existeListaPermissiva()).isFalse();
        assertThat(condicao.existeListaRestritiva()).isTrue();
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor mínimo negativo")
    void deveLancarExcecaoQuandoValorMinimoNegativo() {
        // Act & Assert
        assertThatThrownBy(() -> new Condicao(
                new BigDecimal("-100"),
                new BigDecimal("1000"),
                false,
                false
        ))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O valor mínimo da transação não pode ser negativo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor máximo negativo")
    void deveLancarExcecaoQuandoValorMaximoNegativo() {
        // Act & Assert
        assertThatThrownBy(() -> new Condicao(
                new BigDecimal("100"),
                new BigDecimal("-1000"),
                false,
                false
        ))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O valor máximo da transação não pode ser negativo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor mínimo maior que máximo")
    void deveLancarExcecaoQuandoValorMinimoMaiorQueMaximo() {
        // Act & Assert
        assertThatThrownBy(() -> new Condicao(
                new BigDecimal("2000"),
                new BigDecimal("1000"),
                false,
                false
        ))
        .isInstanceOf(RegraInvalidaException.class);
    }

    @Test
    @DisplayName("Deve lançar exceção quando sem faixa e sem lista")
    void deveLancarExcecaoQuandoSemFaixaESemLista() {
        // Act & Assert
        assertThatThrownBy(() -> new Condicao(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                false,
                false
        ))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("A condição deve possuir valores referentes a faixa de valor ou lista.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando múltiplas condições")
    void deveLancarExcecaoQuandoMultiplasCondicoes() {
        // Act & Assert - faixa + lista permissiva
        assertThatThrownBy(() -> new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                true,
                false
        ))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("A regra deve possuir apenas uma condição por vez.");
    }

    @Test
    @DisplayName("Deve aceitar null para valores e converter para ZERO")
    void deveAceitarNullParaValoresEConverterParaZero() {
        // Act
        Condicao condicao = new Condicao(null, null, true, false);

        // Assert
        assertThat(condicao.getValorMinimo()).isEqualTo(BigDecimal.ZERO);
        assertThat(condicao.getValorMaximo()).isEqualTo(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Deve validar faixa de valor quando valor atende")
    void deveValidarFaixaDeValorQuandoValorAtende() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("500"));

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve validar faixa de valor quando valor é igual ao mínimo")
    void deveValidarFaixaDeValorQuandoValorEhIgualAoMinimo() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("100"));

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve validar faixa de valor quando valor é igual ao máximo")
    void deveValidarFaixaDeValorQuandoValorEhIgualAoMaximo() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("1000"));

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve rejeitar valor abaixo do mínimo")
    void deveRejeitarValorAbaixoDoMinimo() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("50"));

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("Deve rejeitar valor acima do máximo")
    void deveRejeitarValorAcimaDoMaximo() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("1500"));

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("Deve aceitar faixa sem teto (máximo zero)")
    void deveAceitarFaixaSemTeto() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                BigDecimal.ZERO,
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(new BigDecimal("1000000"));

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve retornar false para faixa quando valor é null")
    void deveRetornarFalseParaFaixaQuandoValorEhNull() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        boolean resultado = condicao.atendeFaixaValor(null);

        // Assert
        assertThat(resultado).isFalse();
    }

    @Test
    @DisplayName("Deve existir lista permissiva quando configurado")
    void deveExistirListaPermissivaQuandoConfigurado() {
        // Arrange
        Condicao condicao = new Condicao(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                true,
                false
        );

        // Assert
        assertThat(condicao.existeListaPermissiva()).isTrue();
    }

    @Test
    @DisplayName("Deve existir lista restritiva quando configurado")
    void deveExistirListaRestritivaQuandoConfigurado() {
        // Arrange
        Condicao condicao = new Condicao(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                false,
                true
        );

        // Assert
        assertThat(condicao.existeListaRestritiva()).isTrue();
    }

    @Test
    @DisplayName("Deve existir faixa valor quando mínimo e máximo maiores que zero")
    void deveExistirFaixaValorQuandoMinimoEMaximoMaioresQueZero() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Assert
        assertThat(condicao.existeFaixaValor()).isTrue();
    }

    @Test
    @DisplayName("Deve permitir setters")
    void devePermitirSetters() {
        // Arrange
        Condicao condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        condicao.setValorMinimo(new BigDecimal("200"));
        condicao.setEmListaPermissiva(true);

        // Assert
        assertThat(condicao.getValorMinimo()).isEqualTo(new BigDecimal("200"));
    }
}
