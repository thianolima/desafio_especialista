package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.*;
import br.com.thianolima.core.provider.BuscarRegras;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListarRegrasUseCase - Testes Unitários")
class ListarRegrasUseCaseTest {

    @Mock
    private BuscarRegras buscarRegras;

    @InjectMocks
    private ListarRegrasUseCase useCase;

    @Test
    @DisplayName("Deve listar todas as regras")
    void deveListarTodasAsRegras() {
        // Arrange
        List<Regra> regrasMock = List.of(
                new Regra(
                        1L,
                        "R1",
                        TipoTransacaoEnum.PIX,
                        new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                        new Acao(50, TipoAcaoEnum.SOMAR),
                        true
                ),
                new Regra(
                        2L,
                        "R2",
                        TipoTransacaoEnum.TED,
                        new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                        new Acao(100, TipoAcaoEnum.SOMAR),
                        true
                )
        );

        when(buscarRegras.executar()).thenReturn(regrasMock);

        // Act
        List<Regra> resultado = useCase.executar();

        // Assert
        assertThat(resultado).hasSize(2);
        assertThat(resultado).isEqualTo(regrasMock);
        verify(buscarRegras).executar();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não há regras")
    void deveRetornarListaVaziaQuandoNaoHaRegras() {
        // Arrange
        when(buscarRegras.executar()).thenReturn(List.of());

        // Act
        List<Regra> resultado = useCase.executar();

        // Assert
        assertThat(resultado).isEmpty();
        verify(buscarRegras).executar();
    }

    @Test
    @DisplayName("Deve retornar regras em ordem de busca")
    void deveRetornarRegrasEmOrdenDeBusca() {
        // Arrange
        Regra regra1 = new Regra(
                1L,
                "R1",
                TipoTransacaoEnum.CARTAO,
                new Condicao(new BigDecimal("50"), new BigDecimal("500"), false, false),
                new Acao(25, TipoAcaoEnum.SOMAR),
                true
        );

        Regra regra2 = new Regra(
                2L,
                "R2",
                TipoTransacaoEnum.TODOS,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, false, true),
                new Acao(75, TipoAcaoEnum.SUBTRAIR),
                true
        );

        List<Regra> regrasMock = List.of(regra1, regra2);

        when(buscarRegras.executar()).thenReturn(regrasMock);

        // Act
        List<Regra> resultado = useCase.executar();

        // Assert
        assertThat(resultado.get(0)).isEqualTo(regra1);
        assertThat(resultado.get(1)).isEqualTo(regra2);
    }

    @Test
    @DisplayName("Deve chamar buscarRegras exatamente uma vez")
    void deveCharmarBuscarRegrasExatamenteUmaVez() {
        // Arrange
        when(buscarRegras.executar()).thenReturn(List.of());

        // Act
        useCase.executar();

        // Assert
        verify(buscarRegras, times(1)).executar();
    }
}
