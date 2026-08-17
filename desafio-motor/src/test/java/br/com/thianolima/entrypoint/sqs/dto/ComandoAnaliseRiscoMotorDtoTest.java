package br.com.thianolima.entrypoint.sqs.dto;

import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ComandoAnaliseRiscoMotorDto - Testes Unitários")
class ComandoAnaliseRiscoMotorDtoTest {

    private UUID analiseId;
    private TipoTransacaoEnum tipoTransacao;
    private BigDecimal valorTransacao;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        tipoTransacao = TipoTransacaoEnum.PIX;
        valorTransacao = new BigDecimal("1000.50");
        emListaPermissiva = true;
        emListaRestritiva = false;
    }

    @Test
    @DisplayName("Deve criar DTO com sucesso")
    void deveCriarDtoComSucesso() {
        // Act
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();

        // Assert
        assertThat(dto).isNotNull();
    }

    @Test
    @DisplayName("Deve acessar analiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.analiseId = analiseId;

        // Act
        UUID idObtido = dto.getAnaliseId();

        // Assert
        assertThat(idObtido).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar tipoTransacao via getter")
    void deveAcessarTipoTransacaoViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.tipoTransacao = tipoTransacao;

        // Act
        TipoTransacaoEnum resultadoObtido = dto.getTipoTransacao();

        // Assert
        assertThat(resultadoObtido).isEqualTo(tipoTransacao);
    }

    @Test
    @DisplayName("Deve acessar valorTransacao via getter")
    void deveAcessarValorTransacaoViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.valorTransacao = valorTransacao;

        // Act
        BigDecimal resultadoObtido = dto.getValorTransacao();

        // Assert
        assertThat(resultadoObtido).isEqualTo(valorTransacao);
    }

    @Test
    @DisplayName("Deve acessar emListaPermissiva via getter")
    void deveAcessarEmListaPermissivaViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.emListaPermissiva = emListaPermissiva;

        // Act
        Boolean resultadoObtido = dto.getEmListaPermissiva();

        // Assert
        assertThat(resultadoObtido).isEqualTo(emListaPermissiva);
    }

    @Test
    @DisplayName("Deve acessar emListaRestritiva via getter")
    void deveAcessarEmListaRestritivaViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.emListaRestritiva = emListaRestritiva;

        // Act
        Boolean resultadoObtido = dto.getEmListaRestritiva();

        // Assert
        assertThat(resultadoObtido).isEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve permitir atribuição direta aos campos")
    void devePermitirAtribuicaoDiretaAosCampos() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();

        // Act
        dto.analiseId = analiseId;
        dto.tipoTransacao = tipoTransacao;
        dto.valorTransacao = valorTransacao;
        dto.emListaPermissiva = emListaPermissiva;
        dto.emListaRestritiva = emListaRestritiva;

        // Assert
        assertThat(dto.analiseId).isEqualTo(analiseId);
        assertThat(dto.tipoTransacao).isEqualTo(tipoTransacao);
        assertThat(dto.valorTransacao).isEqualTo(valorTransacao);
        assertThat(dto.emListaPermissiva).isEqualTo(emListaPermissiva);
        assertThat(dto.emListaRestritiva).isEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve permitir valores null")
    void devePermitirValoresNull() {
        // Act
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();
        dto.analiseId = null;
        dto.tipoTransacao = null;
        dto.valorTransacao = null;
        dto.emListaPermissiva = null;
        dto.emListaRestritiva = null;

        // Assert
        assertThat(dto.analiseId).isNull();
        assertThat(dto.tipoTransacao).isNull();
        assertThat(dto.valorTransacao).isNull();
        assertThat(dto.emListaPermissiva).isNull();
        assertThat(dto.emListaRestritiva).isNull();
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes tipos de transação")
    void deveTrabalharComDiferentesTiposDeTransacao() {
        // Arrange & Act
        ComandoAnaliseRiscoMotorDto dto1 = new ComandoAnaliseRiscoMotorDto();
        dto1.tipoTransacao = TipoTransacaoEnum.PIX;

        ComandoAnaliseRiscoMotorDto dto2 = new ComandoAnaliseRiscoMotorDto();
        dto2.tipoTransacao = TipoTransacaoEnum.TED;

        ComandoAnaliseRiscoMotorDto dto3 = new ComandoAnaliseRiscoMotorDto();
        dto3.tipoTransacao = TipoTransacaoEnum.CARTAO;

        // Assert
        assertThat(dto1.tipoTransacao).isEqualTo(TipoTransacaoEnum.PIX);
        assertThat(dto2.tipoTransacao).isEqualTo(TipoTransacaoEnum.TED);
        assertThat(dto3.tipoTransacao).isEqualTo(TipoTransacaoEnum.CARTAO);
    }

    @Test
    @DisplayName("Deve trabalhar com valores BigDecimal diferentes")
    void deveTrabalharComValoresBigDecimalDiferentes() {
        // Arrange & Act
        ComandoAnaliseRiscoMotorDto dto1 = new ComandoAnaliseRiscoMotorDto();
        dto1.valorTransacao = new BigDecimal("100.00");

        ComandoAnaliseRiscoMotorDto dto2 = new ComandoAnaliseRiscoMotorDto();
        dto2.valorTransacao = new BigDecimal("1000.99");

        ComandoAnaliseRiscoMotorDto dto3 = new ComandoAnaliseRiscoMotorDto();
        dto3.valorTransacao = BigDecimal.ZERO;

        // Assert
        assertThat(dto1.valorTransacao).isEqualTo(new BigDecimal("100.00"));
        assertThat(dto2.valorTransacao).isEqualTo(new BigDecimal("1000.99"));
        assertThat(dto3.valorTransacao).isEqualTo(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();

        // Act
        ComandoAnaliseRiscoMotorDto dto1 = new ComandoAnaliseRiscoMotorDto();
        dto1.analiseId = id1;
        dto1.tipoTransacao = TipoTransacaoEnum.PIX;

        ComandoAnaliseRiscoMotorDto dto2 = new ComandoAnaliseRiscoMotorDto();
        dto2.analiseId = id2;
        dto2.tipoTransacao = TipoTransacaoEnum.TED;

        // Assert
        assertThat(dto1.analiseId).isNotEqualTo(dto2.analiseId);
        assertThat(dto1.tipoTransacao).isNotEqualTo(dto2.tipoTransacao);
    }

    @Test
    @DisplayName("Deve permitir modificação de campos múltiplas vezes")
    void devePermitirModificacaoDeCamposMultiplasTimes() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto();

        // Act & Assert
        dto.emListaPermissiva = true;
        assertThat(dto.emListaPermissiva).isTrue();

        dto.emListaPermissiva = false;
        assertThat(dto.emListaPermissiva).isFalse();

        dto.emListaPermissiva = null;
        assertThat(dto.emListaPermissiva).isNull();
    }

    @Test
    @DisplayName("Deve trabalhar com combinações de valores booleanos")
    void deveTrabalharComCombinacoesDeLista() {
        // Arrange & Act
        ComandoAnaliseRiscoMotorDto dto1 = new ComandoAnaliseRiscoMotorDto();
        dto1.emListaPermissiva = true;
        dto1.emListaRestritiva = false;

        ComandoAnaliseRiscoMotorDto dto2 = new ComandoAnaliseRiscoMotorDto();
        dto2.emListaPermissiva = false;
        dto2.emListaRestritiva = true;

        ComandoAnaliseRiscoMotorDto dto3 = new ComandoAnaliseRiscoMotorDto();
        dto3.emListaPermissiva = true;
        dto3.emListaRestritiva = true;

        ComandoAnaliseRiscoMotorDto dto4 = new ComandoAnaliseRiscoMotorDto();
        dto4.emListaPermissiva = false;
        dto4.emListaRestritiva = false;

        // Assert
        assertThat(dto1.emListaPermissiva).isTrue();
        assertThat(dto1.emListaRestritiva).isFalse();
        assertThat(dto2.emListaPermissiva).isFalse();
        assertThat(dto2.emListaRestritiva).isTrue();
        assertThat(dto3.emListaPermissiva).isTrue();
        assertThat(dto3.emListaRestritiva).isTrue();
        assertThat(dto4.emListaPermissiva).isFalse();
        assertThat(dto4.emListaRestritiva).isFalse();
    }
}
