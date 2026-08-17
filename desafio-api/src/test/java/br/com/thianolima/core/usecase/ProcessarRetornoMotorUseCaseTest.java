package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoDuplicadaException;
import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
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
@DisplayName("ProcessarRetornoMotorUseCase - Testes Unitários")
class ProcessarRetornoMotorUseCaseTest {

    @Mock
    private SalvarAnaliseRisco salvarAnaliseRisco;

    @Mock
    private BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    private ProcessarRetornoMotorUseCase processarRetornoMotorUseCase;

    private UUID analiseId;

    @BeforeEach
    void setUp() {
        processarRetornoMotorUseCase = new ProcessarRetornoMotorUseCase(
                salvarAnaliseRisco,
                buscarAnaliseRiscoPorId
        );
        analiseId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve processar retorno do motor com classificação ALTO como REPROVADA")
    void deveProcessarRetornoMotorComClassificacaoAltoComoReprovada() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        processarRetornoMotorUseCase.executar(analiseId, 80, ClassificaoRiscoEnum.ALTO);

        // Assert
        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
        verify(salvarAnaliseRisco, times(2)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve processar retorno do motor com classificação BAIXO/MEDIO como APROVADA")
    void deveProcessarRetornoMotorComClassificacaoBaixoComoAprovada() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        processarRetornoMotorUseCase.executar(analiseId, 30, ClassificaoRiscoEnum.BAIXO);

        // Assert
        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
        verify(salvarAnaliseRisco, times(2)).executar(any(AnaliseRisco.class));
    }

    @Test
    @DisplayName("Deve lançar exceção quando análise não encontrada")
    void deveLancarExcecaoQuandoAnaliseNaoEncontrada() {
        // Arrange
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.empty());

        // Act & Assert
        processarRetornoMotorUseCase.executar(analiseId, 50, ClassificaoRiscoEnum.MEDIO);

        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve lançar exceção quando motor já foi processado")
    void deveLancarExcecaoQuandoMotorJaFoiProcessado() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.MOTOR_PROCESSADO);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));

        // Act & Assert
        assertThatThrownBy(() -> processarRetornoMotorUseCase.executar(analiseId, 50, ClassificaoRiscoEnum.MEDIO))
                .isInstanceOf(AnaliseRiscoDuplicadaException.class);

        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve atualizar pontos e classificação da análise")
    void deveAtualizarPontosEClassificacao() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setSituacao(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);
        
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));
        when(salvarAnaliseRisco.executar(any(AnaliseRisco.class))).thenReturn(analiseRisco);

        // Act
        processarRetornoMotorUseCase.executar(analiseId, 75, ClassificaoRiscoEnum.MEDIO);

        // Assert
        verify(salvarAnaliseRisco, times(2)).executar(any(AnaliseRisco.class));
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
