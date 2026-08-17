package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.RegraInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Regra - Testes Unitários")
class RegraTest {

    private Long id;
    private String codigo;
    private TipoTransacaoEnum tipoTransacao;
    private Condicao condicao;
    private Acao acao;
    private Boolean ativo;

    @BeforeEach
    void setUp() {
        id = 1L;
        codigo = "REGRA_001";
        tipoTransacao = TipoTransacaoEnum.PIX;
        condicao = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );
        acao = new Acao(50, TipoAcaoEnum.SOMAR);
        ativo = true;
    }

    @Test
    @DisplayName("Deve criar regra com construtor completo")
    void deveCriarRegraComConstrutorCompleto() {
        // Act
        Regra regra = new Regra(id, codigo, tipoTransacao, condicao, acao, ativo);

        // Assert
        assertThat(regra).isNotNull();
        assertThat(regra.getId()).isEqualTo(id);
        assertThat(regra.getCodigo()).isEqualTo(codigo);
        assertThat(regra.getTipoTransacao()).isEqualTo(tipoTransacao);
        assertThat(regra.getCondicao()).isEqualTo(condicao);
        assertThat(regra.getAcao()).isEqualTo(acao);
        assertThat(regra.getAtivo()).isTrue();
    }

    @Test
    @DisplayName("Deve criar regra com construtor simples")
    void deveCriarRegraComConstrutorSimples() {
        // Act
        Regra regra = new Regra(tipoTransacao, condicao, acao);

        // Assert
        assertThat(regra).isNotNull();
        assertThat(regra.getId()).isNull();
        assertThat(regra.getTipoTransacao()).isEqualTo(tipoTransacao);
        assertThat(regra.getCondicao()).isEqualTo(condicao);
        assertThat(regra.getAcao()).isEqualTo(acao);
        assertThat(regra.getAtivo()).isTrue();
    }

    @Test
    @DisplayName("Deve gerar código quando não informado")
    void deveGerarCodigoQuandoNaoInformado() {
        // Act
        Regra regra = new Regra(id, null, tipoTransacao, condicao, acao, ativo);

        // Assert
        assertThat(regra.getCodigo()).isNotNull();
        assertThat(regra.getCodigo()).contains("PIX");
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo transação é null")
    void deveLancarExcecaoQuandoTipoTransacaoEhNull() {
        // Act & Assert
        assertThatThrownBy(() -> new Regra(id, codigo, null, condicao, acao, ativo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("O tipo de transação não pode ser nulo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando condição é null")
    void deveLancarExcecaoQuandoCondicaoEhNull() {
        // Act & Assert
        assertThatThrownBy(() -> new Regra(id, codigo, tipoTransacao, null, acao, ativo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("A condição da regra não podem ser nula.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando ação é null")
    void deveLancarExcecaoQuandoAcaoEhNull() {
        // Act & Assert
        assertThatThrownBy(() -> new Regra(id, codigo, tipoTransacao, condicao, null, ativo))
        .isInstanceOf(RegraInvalidaException.class)
        .hasMessage("A ação da regra não pode ser nula.");
    }

    @Test
    @DisplayName("Deve ativo padrão como true quando null")
    void deveAtivoPadraoComoTrueQuandoNull() {
        // Act
        Regra regra = new Regra(id, codigo, tipoTransacao, condicao, acao, null);

        // Assert
        assertThat(regra.getAtivo()).isTrue();
    }

    @Test
    @DisplayName("Deve ativo como false quando informado false")
    void deveAtivoComoFalseQuandoInformadoFalse() {
        // Act
        Regra regra = new Regra(id, codigo, tipoTransacao, condicao, acao, false);

        // Assert
        assertThat(regra.getAtivo()).isFalse();
    }

    @Test
    @DisplayName("Deve gerar código com faixa de valor")
    void deveGerarCodigoComFaixaDeValor() {
        // Arrange
        Condicao condicaoComFaixa = new Condicao(
                new BigDecimal("100"),
                new BigDecimal("1000"),
                false,
                false
        );

        // Act
        Regra regra = new Regra(tipoTransacao, condicaoComFaixa, acao);

        // Assert
        assertThat(regra.getCodigo())
        .contains("PIX")
        .contains("VALOR")
        .contains("100")
        .contains("1000");
    }

    @Test
    @DisplayName("Deve gerar código com faixa sem teto")
    void deveGerarCodigoComFaixaSemTeto() {
        // Arrange
        Condicao condicaoSemTeto = new Condicao(
                new BigDecimal("100"),
                BigDecimal.ZERO,
                false,
                false
        );

        // Act
        Regra regra = new Regra(tipoTransacao, condicaoSemTeto, acao);

        // Assert
        assertThat(regra.getCodigo())
        .contains("PIX")
        .contains("ACIMA")
        .contains("100");
    }

    @Test
    @DisplayName("Deve gerar código com lista permissiva")
    void deveGerarCodigoComListaPermissiva() {
        // Arrange
        Condicao condicaoPermissiva = new Condicao(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                true,
                false
        );

        // Act
        Regra regra = new Regra(tipoTransacao, condicaoPermissiva, acao);

        // Assert
        assertThat(regra.getCodigo())
        .contains("PIX")
        .contains("LISTA_PERMISSIVA");
    }

    @Test
    @DisplayName("Deve gerar código com lista restritiva")
    void deveGerarCodigoComListaRestritiva() {
        // Arrange
        Condicao condicaoRestritiva = new Condicao(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                false,
                true
        );

        // Act
        Regra regra = new Regra(tipoTransacao, condicaoRestritiva, acao);

        // Assert
        assertThat(regra.getCodigo())
        .contains("PIX")
        .contains("LISTA_RESTRITIVA");
    }

    @Test
    @DisplayName("Deve permitir setters")
    void devePermitirSetters() {
        // Arrange
        Regra regra = new Regra(id, codigo, tipoTransacao, condicao, acao, ativo);

        // Act
        regra.setId(2L);
        regra.setCodigo("NOVO_CODIGO");
        regra.setAtivo(false);

        // Assert
        assertThat(regra.getId()).isEqualTo(2L);
        assertThat(regra.getCodigo()).isEqualTo("NOVO_CODIGO");
        assertThat(regra.getAtivo()).isFalse();
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes tipos de transação")
    void deveTrabalharComDiferentesTiposDeTransacao() {
        // Act & Assert
        assertThatCode(() -> new Regra(tipoTransacao, condicao, acao))
        .doesNotThrowAnyException();

        assertThatCode(() -> new Regra(TipoTransacaoEnum.TED, condicao, acao))
        .doesNotThrowAnyException();

        assertThatCode(() -> new Regra(TipoTransacaoEnum.CARTAO, condicao, acao))
        .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        Condicao condicao2 = new Condicao(
                new BigDecimal("500"),
                new BigDecimal("2000"),
                false,
                false
        );

        // Act
        Regra regra1 = new Regra(1L, "R1", TipoTransacaoEnum.PIX, condicao, acao, true);
        Regra regra2 = new Regra(2L, "R2", TipoTransacaoEnum.TED, condicao2, acao, false);

        // Assert
        assertThat(regra1.getId()).isNotEqualTo(regra2.getId());
        assertThat(regra1.getCodigo()).isNotEqualTo(regra2.getCodigo());
        assertThat(regra1.getTipoTransacao()).isNotEqualTo(regra2.getTipoTransacao());
    }
}
