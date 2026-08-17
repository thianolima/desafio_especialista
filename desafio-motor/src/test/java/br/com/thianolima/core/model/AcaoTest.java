package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Acao - Testes Unitários")
class AcaoTest {

    private Integer valor;
    private TipoAcaoEnum tipo;

    @BeforeEach
    void setUp() {
        valor = 100;
        tipo = TipoAcaoEnum.SOMAR;
    }

    @Test
    @DisplayName("Deve criar ação com sucesso")
    void deveCriarAcaoComSucesso() {
        // Act
        Acao acao = new Acao(valor, tipo);

        // Assert
        assertThat(acao).isNotNull();
        assertThat(acao.getValor()).isEqualTo(valor);
        assertThat(acao.getTipo()).isEqualTo(tipo);
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo é null")
    void deveLancarExcecaoQuandoTipoEhNull() {
        // Act & Assert
        assertThatThrownBy(() -> new Acao(valor, null))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O tipo de ação não pode ser nulo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor é null")
    void deveLancarExcecaoQuandoValorEhNull() {
        // Act & Assert
        assertThatThrownBy(() -> new Acao(null, tipo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O valor dos pontos não podem ser nulo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor é zero")
    void deveLancarExcecaoQuandoValorEhZero() {
        // Act & Assert
        assertThatThrownBy(() -> new Acao(0, tipo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O valor dos pontos da ação deve ser maior que zero.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor é negativo")
    void deveLancarExcecaoQuandoValorEhNegativo() {
        // Act & Assert
        assertThatThrownBy(() -> new Acao(-10, tipo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O valor dos pontos da ação deve ser maior que zero.");
    }

    @Test
    @DisplayName("Deve aceitar valor positivo com tipo SOMAR")
    void deveAceitarValorPositivoComTipoSomar() {
        // Act
        Acao acao = new Acao(50, TipoAcaoEnum.SOMAR);

        // Assert
        assertThat(acao.getValor()).isEqualTo(50);
        assertThat(acao.getTipo()).isEqualTo(TipoAcaoEnum.SOMAR);
    }

    @Test
    @DisplayName("Deve aceitar valor positivo com tipo SUBTRAIR")
    void deveAceitarValorPositivoComTipoSubtrair() {
        // Act
        Acao acao = new Acao(50, TipoAcaoEnum.SUBTRAIR);

        // Assert
        assertThat(acao.getValor()).isEqualTo(50);
        assertThat(acao.getTipo()).isEqualTo(TipoAcaoEnum.SUBTRAIR);
    }

    @Test
    @DisplayName("Deve retornar valor positivo quando tipo é SOMAR")
    void deveRetornarValorPositivoQuandoTipoEhSomar() {
        // Arrange
        Acao acao = new Acao(100, TipoAcaoEnum.SOMAR);

        // Act
        Integer resultado = acao.getValorParaScore();

        // Assert
        assertThat(resultado).isEqualTo(100);
    }

    @Test
    @DisplayName("Deve retornar valor negativo quando tipo é SUBTRAIR")
    void deveRetornarValorNegativoQuandoTipoEhSubtrair() {
        // Arrange
        Acao acao = new Acao(100, TipoAcaoEnum.SUBTRAIR);

        // Act
        Integer resultado = acao.getValorParaScore();

        // Assert
        assertThat(resultado).isEqualTo(-100);
    }

    @Test
    @DisplayName("Deve permitir modificação via setter de valor")
    void devePermitirModificacaoViaSetterDeValor() {
        // Arrange
        Acao acao = new Acao(100, tipo);

        // Act
        acao.setValor(200);

        // Assert
        assertThat(acao.getValor()).isEqualTo(200);
    }

    @Test
    @DisplayName("Deve permitir modificação via setter de tipo")
    void devePermitirModificacaoViaSetterDeTipo() {
        // Arrange
        Acao acao = new Acao(valor, TipoAcaoEnum.SOMAR);

        // Act
        acao.setTipo(TipoAcaoEnum.SUBTRAIR);

        // Assert
        assertThat(acao.getTipo()).isEqualTo(TipoAcaoEnum.SUBTRAIR);
    }

    @Test
    @DisplayName("Deve trabalhar com valores grandes")
    void deveTrabalharComValoresGrandes() {
        // Arrange
        Integer valorGrande = Integer.MAX_VALUE;

        // Act
        Acao acao = new Acao(valorGrande, tipo);

        // Assert
        assertThat(acao.getValor()).isEqualTo(valorGrande);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Act
        Acao acao1 = new Acao(100, TipoAcaoEnum.SOMAR);
        Acao acao2 = new Acao(200, TipoAcaoEnum.SUBTRAIR);

        // Assert
        assertThat(acao1.getValor()).isNotEqualTo(acao2.getValor());
        assertThat(acao1.getTipo()).isNotEqualTo(acao2.getTipo());
    }

    @Test
    @DisplayName("Deve calcular score correto para múltiplas ações")
    void deveCalcularScoreCorretoParaMúltiplasAcoes() {
        // Arrange
        Acao acaoSomar = new Acao(100, TipoAcaoEnum.SOMAR);
        Acao acaoSubtrair = new Acao(50, TipoAcaoEnum.SUBTRAIR);

        // Act
        Integer resultadoSomar = acaoSomar.getValorParaScore();
        Integer resultadoSubtrair = acaoSubtrair.getValorParaScore();

        // Assert
        assertThat(resultadoSomar).isEqualTo(100);
        assertThat(resultadoSubtrair).isEqualTo(-50);
        assertThat(resultadoSomar + resultadoSubtrair).isEqualTo(50);
    }
}
