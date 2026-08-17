package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraNaoEncontradaException;
import br.com.thianolima.core.model.*;
import br.com.thianolima.core.provider.BuscarRegraPorId;
import br.com.thianolima.core.provider.ExcluirRegra;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ExcluirRegraUseCase - Testes Unitários")
class ExcluirRegraUseCaseTest {

    @Mock
    private BuscarRegraPorId buscarRegraPorId;

    @Mock
    private ExcluirRegra excluirRegra;

    @InjectMocks
    private ExcluirRegraUseCase useCase;

    private Long regraId;
    private Regra regraExistente;

    @BeforeEach
    void setUp() {
        regraId = 1L;
        regraExistente = new Regra(
                regraId,
                "REGRA_001",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR),
                true
        );
    }

    @Test
    @DisplayName("Deve excluir regra com sucesso")
    void deveExcluirRegraComSucesso() {
        // Arrange
        when(buscarRegraPorId.executar(regraId)).thenReturn(Optional.of(regraExistente));

        // Act
        useCase.executar(regraId);

        // Assert
        verify(buscarRegraPorId).executar(regraId);
        verify(excluirRegra).executar(regraId);
    }

    @Test
    @DisplayName("Deve lançar exceção quando regra não encontrada")
    void deveLancarExcecaoQuandoRegraNaoEncontrada() {
        // Arrange
        when(buscarRegraPorId.executar(regraId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraId))
        .isInstanceOf(RegraNaoEncontradaException.class);

        verify(excluirRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve não excluir quando regra não existe")
    void deveNaoExcluirQuandoRegraNaoExiste() {
        // Arrange
        when(buscarRegraPorId.executar(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(999L))
        .isInstanceOf(RegraNaoEncontradaException.class);

        verify(excluirRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve buscar regra antes de excluir")
    void deveBuscarRegraAntesDeExcluir() {
        // Arrange
        when(buscarRegraPorId.executar(regraId)).thenReturn(Optional.of(regraExistente));

        // Act
        useCase.executar(regraId);

        // Assert
        verify(buscarRegraPorId).executar(regraId);
        verify(excluirRegra).executar(regraId);
    }

    @Test
    @DisplayName("Deve excluir múltiplas regras sequencialmente")
    void deveExcluirMultiplasRegrasSequencialmente() {
        // Arrange
        Regra regra2 = new Regra(2L, "R2", TipoTransacaoEnum.TED, new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false), new Acao(100, TipoAcaoEnum.SOMAR), true);

        when(buscarRegraPorId.executar(1L)).thenReturn(Optional.of(regraExistente));
        when(buscarRegraPorId.executar(2L)).thenReturn(Optional.of(regra2));

        // Act
        useCase.executar(1L);
        useCase.executar(2L);

        // Assert
        verify(excluirRegra).executar(1L);
        verify(excluirRegra).executar(2L);
    }
}
