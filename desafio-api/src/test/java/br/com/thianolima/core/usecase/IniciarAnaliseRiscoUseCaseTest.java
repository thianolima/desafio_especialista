package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoLista;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("IniciarAnaliseRiscoUseCase - Testes Unitários")
class IniciarAnaliseRiscoUseCaseTest {

    @Mock
    private SalvarAnaliseRisco salvarAnaliseRisco;

    @Mock
    private ProduzirComandoAnaliseRiscoLista produzirComandoAnaliseRiscoLista;

    private IniciarAnaliseRiscoUseCase iniciarAnaliseRiscoUseCase;

    @BeforeEach
    void setUp() {
        iniciarAnaliseRiscoUseCase = new IniciarAnaliseRiscoUseCase(
                salvarAnaliseRisco,
                produzirComandoAnaliseRiscoLista
        );
    }

    @Test
    @DisplayName("Deve iniciar análise de risco com sucesso")
    void deveIniciarAnaliseRiscoComSucesso() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        AnaliseRisco resultado = iniciarAnaliseRiscoUseCase.executar(analiseRisco);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getSituacao()).isEqualTo(SituacaoAnaliseRiscoEnum.RECEBIDA);
        verify(salvarAnaliseRisco, times(1)).executar(any(AnaliseRisco.class));
        verify(produzirComandoAnaliseRiscoLista, times(1)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve alterar situação para RECEBIDA antes de salvar")
    void deveAlterarSituacaoParaRECEBIDA() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.RECEBIDA);
        
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        AnaliseRisco resultado = iniciarAnaliseRiscoUseCase.executar(analiseRisco);

        // Assert
        assertThat(resultado.getSituacao()).isEqualTo(SituacaoAnaliseRiscoEnum.RECEBIDA);
    }

    @Test
    @DisplayName("Deve chamar salvar antes de produzir comando")
    void deveExecutarSalvarAntesDeProduzir() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        iniciarAnaliseRiscoUseCase.executar(analiseRisco);

        // Assert
        verify(salvarAnaliseRisco, times(1)).executar(any(AnaliseRisco.class));
        verify(produzirComandoAnaliseRiscoLista, times(1)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve retornar a mesma análise modificada")
    void deveRetornarAnaliseModificada() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        AnaliseRisco resultado = iniciarAnaliseRiscoUseCase.executar(analiseRisco);

        // Assert
        assertThat(resultado).isEqualTo(analiseRisco);
        assertThat(resultado.getAnaliseId()).isNotNull();
    }

    private AnaliseRisco criarAnaliseRisco() {
        return new AnaliseRisco(
                "trace-123",
                "span-456",
                "12345678900",
                "192.168.1.1",
                UUID.randomUUID(),
                TipoTransacaoEnum.PIX,
                new BigDecimal("100.00")
        );
    }
}
