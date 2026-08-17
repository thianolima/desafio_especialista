package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.AnaliseRiscoNaoEncontradaException;
import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("BuscarUltimaEtapaAnaliseRiscoUseCase - Testes Unitários")
class BuscarUltimaEtapaAnaliseRiscoUseCaseTest {

    @Mock
    private BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId;

    private BuscarUltimaEtapaAnaliseRiscoUseCase buscarUltimaEtapaAnaliseRiscoUseCase;

    private UUID analiseId;

    @BeforeEach
    void setUp() {
        buscarUltimaEtapaAnaliseRiscoUseCase = new BuscarUltimaEtapaAnaliseRiscoUseCase(
                buscarAnaliseRiscoPorId
        );
        analiseId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve buscar análise de risco com sucesso")
    void deveBuscarAnaliseRiscoComSucesso() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));

        // Act
        AnaliseRisco resultado = buscarUltimaEtapaAnaliseRiscoUseCase.executar(analiseId);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado).isEqualTo(analiseRisco);
        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve lançar exceção quando análise não é encontrada")
    void deveLancarExcecaoQuandoAnaliseNaoEncontrada() {
        // Arrange
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> buscarUltimaEtapaAnaliseRiscoUseCase.executar(analiseId))
                .isInstanceOf(AnaliseRiscoNaoEncontradaException.class)
                .hasMessage("Análise de risco não encontrada");

        verify(buscarAnaliseRiscoPorId, times(1)).executar(analiseId);
    }

    @Test
    @DisplayName("Deve retornar a mesma análise buscada")
    void deveRetornarMesmaAnaliseBuscada() {
        // Arrange
        AnaliseRisco analiseRisco = criarAnaliseRisco();
        analiseRisco.setAnaliseId(analiseId);
        when(buscarAnaliseRiscoPorId.executar(analiseId)).thenReturn(Optional.of(analiseRisco));

        // Act
        AnaliseRisco resultado = buscarUltimaEtapaAnaliseRiscoUseCase.executar(analiseId);

        // Assert
        assertThat(resultado.getAnaliseId()).isEqualTo(analiseId);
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
