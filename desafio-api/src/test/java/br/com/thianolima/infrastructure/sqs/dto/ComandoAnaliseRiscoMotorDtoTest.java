package br.com.thianolima.infrastructure.sqs.dto;

import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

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
        valorTransacao = new BigDecimal("100.00");
        emListaPermissiva = false;
        emListaRestritiva = false;
    }

    @Test
    @DisplayName("Deve criar ComandoAnaliseRiscoMotorDto com sucesso")
    void deveCriarComSucesso() {
        // Act
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva
        );

        // Assert
        assertThat(dto).isNotNull();
        assertThat(dto.analiseId).isEqualTo(analiseId);
        assertThat(dto.tipoTransacao).isEqualTo(tipoTransacao);
        assertThat(dto.valorTransacao).isEqualTo(valorTransacao);
        assertThat(dto.emListaPermissiva).isEqualTo(emListaPermissiva);
        assertThat(dto.emListaRestritiva).isEqualTo(emListaRestritiva);
    }

    @Test
    @DisplayName("Deve acessar análiseId via getter")
    void deveAcessarAnaliseIdViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        UUID resultado = dto.getAnaliseId();

        // Assert
        assertThat(resultado).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve acessar tipoTransacao via getter")
    void deveAcessarTipoTransacaoViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        TipoTransacaoEnum resultado = dto.getTipoTransacao();

        // Assert
        assertThat(resultado).isEqualTo(tipoTransacao);
    }

    @Test
    @DisplayName("Deve acessar valorTransacao via getter")
    void deveAcessarValorTransacaoViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva
        );

        // Act
        BigDecimal resultado = dto.getValorTransacao();

        // Assert
        assertThat(resultado).isEqualByComparingTo(valorTransacao);
    }

    @Test
    @DisplayName("Deve acessar emListaPermissiva via getter")
    void deveAcessarEmListaPermissivaViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                true,
                false
        );

        // Act
        Boolean resultado = dto.getEmListaPermissiva();

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve acessar emListaRestritiva via getter")
    void deveAcessarEmListaRestritivaViaGetter() {
        // Arrange
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                false,
                true
        );

        // Act
        Boolean resultado = dto.getEmListaRestritiva();

        // Assert
        assertThat(resultado).isTrue();
    }

    @Test
    @DisplayName("Deve preservar valores nulos")
    void devePreservarValoresNulos() {
        // Act
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                analiseId,
                tipoTransacao,
                valorTransacao,
                null,
                null
        );

        // Assert
        assertThat(dto.emListaPermissiva).isNull();
        assertThat(dto.emListaRestritiva).isNull();
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes tipos de transação")
    void deveTrabalharComDiferentesTiposTransacao() {
        // Arrange
        TipoTransacaoEnum[] tipos = {TipoTransacaoEnum.PIX, TipoTransacaoEnum.TED, TipoTransacaoEnum.CARTAO};

        for (TipoTransacaoEnum tipo : tipos) {
            // Act
            ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                    analiseId,
                    tipo,
                    valorTransacao,
                    emListaPermissiva,
                    emListaRestritiva
            );

            // Assert
            assertThat(dto.getTipoTransacao()).isEqualTo(tipo);
        }
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes valores de transação")
    void deveTrabalharComDiferentesValoresTransacao() {
        // Arrange
        BigDecimal[] valores = {
                new BigDecimal("0.00"),
                new BigDecimal("100.50"),
                new BigDecimal("99999.99"),
                new BigDecimal("1000000.00")
        };

        for (BigDecimal valor : valores) {
            // Act
            ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                    analiseId,
                    tipoTransacao,
                    valor,
                    emListaPermissiva,
                    emListaRestritiva
            );

            // Assert
            assertThat(dto.getValorTransacao()).isEqualByComparingTo(valor);
        }
    }

    @Test
    @DisplayName("Deve permitir análiseId diferente")
    void devePermitirAnaliseIdDiferente() {
        // Arrange
        UUID outroId = UUID.randomUUID();

        // Act
        ComandoAnaliseRiscoMotorDto dto = new ComandoAnaliseRiscoMotorDto(
                outroId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva
        );

        // Assert
        assertThat(dto.getAnaliseId()).isEqualTo(outroId);
        assertThat(dto.getAnaliseId()).isNotEqualTo(analiseId);
    }
}
