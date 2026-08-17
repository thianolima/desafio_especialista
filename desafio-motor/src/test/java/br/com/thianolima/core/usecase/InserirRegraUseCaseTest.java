package br.com.thianolima.core.usecase;

import br.com.thianolima.core.exception.RegraDuplicadaException;
import br.com.thianolima.core.model.*;
import br.com.thianolima.core.provider.BuscarRegraPorCondicao;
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
@DisplayName("InserirRegraUseCase - Testes Unitários")
class InserirRegraUseCaseTest {

    @Mock
    private SalvarRegra salvarRegra;

    @Mock
    private BuscarRegraPorCondicao buscarRegraPorCondicao;

    @Mock
    private BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores;

    @InjectMocks
    private InserirRegraUseCase useCase;

    private Regra regraNovaComFaixa;

    @BeforeEach
    void setUp() {
        regraNovaComFaixa = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR)
        );
    }

    @Test
    @DisplayName("Deve inserir regra com sucesso")
    void deveInserirRegraComSucesso() {
        // Arrange
        Regra regraRetornada = regraNovaComFaixa;
        regraRetornada.setId(1L);

        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.empty());
        when(buscarRegrasPorFaixaValores.executar(any(), any(), any())).thenReturn(List.of());
        when(salvarRegra.executar(any())).thenReturn(regraRetornada);

        // Act
        Regra resultado = useCase.executar(regraNovaComFaixa);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        verify(salvarRegra).executar(regraNovaComFaixa);
    }

    @Test
    @DisplayName("Deve lançar exceção quando regra com mesma condição já existe")
    void deveLancarExcecaoQuandoRegraDuplicada() {
        // Arrange
        Regra regraExistente = new Regra(
                1L,
                "EXISTENTE",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR),
                true
        );

        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.of(regraExistente));

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraNovaComFaixa))
        .isInstanceOf(RegraDuplicadaException.class);

        verify(salvarRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando faixa colide com regra existente")
    void deveLancarExcecaoQuandoFaixaColide() {
        // Arrange
        Regra regraConflitante = new Regra(
                2L,
                "CONFLITANTE",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("150"), new BigDecimal("900"), false, false),
                new Acao(75, TipoAcaoEnum.SUBTRAIR),
                true
        );

        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.empty());
        when(buscarRegrasPorFaixaValores.executar(any(), any(), any())).thenReturn(List.of(regraConflitante));

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraNovaComFaixa))
        .isInstanceOf(RegraDuplicadaException.class)
        .hasMessage("A faixa de valor informada colide com regras já cadastradas.");

        verify(salvarRegra, never()).executar(any());
    }

    @Test
    @DisplayName("Deve permitir inserir regra com lista permissiva sem validar faixa")
    void devePermitirInserirRegraComListaPermissivaSemValidarFaixa() {
        // Arrange
        Regra regraComLista = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(100, TipoAcaoEnum.SOMAR)
        );

        Regra regraRetornada = regraComLista;
        regraRetornada.setId(1L);

        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.empty());
        when(salvarRegra.executar(any())).thenReturn(regraRetornada);

        // Act
        Regra resultado = useCase.executar(regraComLista);

        // Assert
        assertThat(resultado).isNotNull();
        verify(buscarRegrasPorFaixaValores, never()).executar(any(), any(), any());
    }

    @Test
    @DisplayName("Deve validar duplicidade exata antes de faixa")
    void deveValidarDuplicidadeExataAntesDeFaixa() {
        // Arrange
        Regra regraExistente = new Regra(
                1L,
                "EXISTENTE",
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR),
                true
        );

        when(buscarRegraPorCondicao.executar(any())).thenReturn(Optional.of(regraExistente));

        // Act & Assert
        assertThatThrownBy(() -> useCase.executar(regraNovaComFaixa))
        .isInstanceOf(RegraDuplicadaException.class);

        verify(buscarRegrasPorFaixaValores, never()).executar(any(), any(), any());
    }
}
