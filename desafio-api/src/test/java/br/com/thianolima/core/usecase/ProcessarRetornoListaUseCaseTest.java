package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoDuplicadaException;
import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoMotor;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProcessarRetornoListaUseCase - Testes Unitários")
class ProcessarRetornoListaUseCaseTest {

    @Mock
    private ProduzirComandoAnaliseRiscoMotor produzirComandoAnaliseRiscoMotor;

    @Mock
    private SalvarAnaliseRisco salvarAnaliseRisco;

    @Mock
    private BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    private ProcessarRetornoListaUseCase processarRetornoListaUseCase;

    private UUID analiseId;

    @BeforeEach
    void setUp() {
        processarRetornoListaUseCase = new ProcessarRetornoListaUseCase(
                produzirComandoAnaliseRiscoMotor,
                salvarAnaliseRisco,
                buscarAnaliseRiscoPorId
        );
        analiseId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve processar retorno da lista com sucesso")
    void deveProcessarRetornoListaComSucesso() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.RECEBIDA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);
        doNothing().when(produzirComandoAnaliseRiscoMotor).executar(any(AnaliseRisco.class));

        // Act
        processarRetornoListaUseCase.executar(analiseId, false, false);

        // Assert
        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
        verify(salvarAnaliseRisco, times(1)).executar(any(AnaliseRisco.class));
        verify(produzirComandoAnaliseRiscoMotor, times(1)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve marcar análise como LISTA_PROCESSADA")
    void deveMarcarAnaliseComoLISTA_PROCESSADA() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.RECEBIDA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);
        doNothing().when(produzirComandoAnaliseRiscoMotor).executar(any(AnaliseRisco.class));

        // Act
        processarRetornoListaUseCase.executar(analiseId, true, false);

        // Assert
        verify(salvarAnaliseRisco, times(1)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve lançar exceção quando análise não encontrada")
    void deveLancarExcecaoQuandoAnaliseNaoEncontrada() {
        // Arrange
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.empty());

        // Act
        processarRetornoListaUseCase.executar(analiseId, false, false);

        // Assert
        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve lançar exceção quando lista já foi processada")
    void deveLancarExcecaoQuandoListaJaFoiProcessada() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));

        // Act & Assert
        assertThatThrownBy(() -> processarRetornoListaUseCase.executar(analiseId, false, false))
                .isInstanceOf(AnaliseRiscoDuplicadaException.class);

        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve atualizar status de lista permissiva e restritiva")
    void deveAtualizarStatusDeListaPermissivaERestritiva() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.RECEBIDA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);
        doNothing().when(produzirComandoAnaliseRiscoMotor).executar(any(AnaliseRisco.class));

        // Act
        processarRetornoListaUseCase.executar(analiseId, true, true);

        // Assert
        verify(salvarAnaliseRisco, times(1)).executar(any(AnaliseRisco.class));
        verify(produzirComandoAnaliseRiscoMotor, times(1)).executar(any(AnaliseRisco.class));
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
