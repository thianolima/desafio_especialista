package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.exception.RegraNaoEncontradaException;
import br.com.thianolima.core.model.*;
import br.com.thianolima.core.provider.BuscarRegraPorCondicao;
import br.com.thianolima.core.provider.BuscarRegraPorId;
import br.com.thianolima.core.provider.BuscarRegrasPorFaixaValores;
import br.com.thianolima.core.provider.SalvarRegra;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AlterarRegraUseCase - Testes Unitários")
class AlterarRegraUseCaseTest {

    @Mock
    private SalvarRegra salvarRegra;

    @Mock
    private BuscarRegraPorCondicao buscarRegraPorCondicao;

    @Mock
    private BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores;

    @Mock
    private BuscarRegraPorId buscarRegraPorId;

    @InjectMocks
    private AlterarRegraUseCase useCase;

    private Regra regraExistente;
    private Regra regraAlterada;

    @BeforeEach
    void setUp() {
        regraExistente = new Regra(
                1L,
                "REGRA_001",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR),
                true
        );

        regraAlterada = new Regra(
                1L,
                "REGRA_ALTERADA",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(75, TipoAcaoEnum.SOMAR),
                true
        );
    }

    @Test
    @DisplayName("Deve alterar regra com sucesso")
    void deveAlterarRegraComSucesso() {
        // Arrange
        when(buscarRegraPorId.executar(1L)).thenReturn(Optional.of(regraExistente));
        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.empty());
        when(buscarRegrasPorFaixaValores.executar(any(), any(), any())).thenReturn(List.of());
        when(salvarRegra.executar(any())).thenReturn(regraAlterada);

        // Act
        Regra resultado = useCase.executar(regraAlterada);

        // Assert
        assertThat(resultado).isNotNull();
        verify(salvarRegra).executar(regraAlterada);
    }

    @Test
    @DisplayName("Deve lançar exceção quando regra não existe")
    void deveLancarExcecaoQuandoRegraNaoExiste() {
        // Arrange
        when(buscarRegraPorId.executar(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraAlterada))
        .isInstanceOf(RegraNaoEncontradaException.class);

        verify(salvarRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando faixa colide")
    void deveLancarExcecaoQuandoFaixaColide() {
        // Arrange
        Regra regraConflitante = new Regra(
                2L,
                "CONFLITO",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("150"), new BigDecimal("900"), false, false),
                new Acao(60, TipoAcaoEnum.SOMAR),
                true
        );

        when(buscarRegraPorId.executar(1L)).thenReturn(Optional.of(regraExistente));
        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.empty());
        when(buscarRegrasPorFaixaValores.executar(any(), any(), any())).thenReturn(List.of(regraConflitante));

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraAlterada))
        .isInstanceOf(RegraDuplicadaException.class);

        verify(salvarRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve permitir alterar regra com mesma ID")
    void devePermitirAlterarRegraComMesmaId() {
        // Arrange
        when(buscarRegraPorId.executar(1L)).thenReturn(Optional.of(regraExistente));
        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.of(regraExistente));
        when(buscarRegrasPorFaixaValores.executar(any(), any(), any())).thenReturn(List.of(regraExistente));
        when(salvarRegra.executar(any())).thenReturn(regraAlterada);

        // Act
        Regra resultado = useCase.executar(regraAlterada);

        // Assert
        assertThat(resultado).isNotNull();
        verify(salvarRegra).executar(regraAlterada);
    }

    @Test
    @DisplayName("Deve validar existência antes de duplicidade")
    void deveValidarExistenciaAntesDeDuplicidade() {
        // Arrange
        when(buscarRegraPorId.executar(999L)).thenReturn(Optional.empty());

        Regra regraInexistente = new Regra(
                999L,
                "INEXISTENTE",
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(100, TipoAcaoEnum.SOMAR),
                true
        );

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraInexistente))
        .isInstanceOf(RegraNaoEncontradaException.class);

        verify(buscarRegraPorCondicao, never()).executar(any());
    }
}
