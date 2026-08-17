package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.*;
import br.com.thianolima.core.provider.BuscarRegrasComTiposTransacao;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoMotor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProcessarAnaliseRiscoMotorUseCase - Testes Unitários")
class ProcessarAnaliseRiscoMotorUseCaseTest {

    @Mock
    private BuscarRegrasComTiposTransacao buscarRegrasComTiposTransacao;

    @Mock
    private ProduzirRetornoAnaliseRiscoMotor produzirRetornoAnaliseRiscoMotor;

    @InjectMocks
    private ProcessarAnaliseRiscoMotorUseCase useCase;

    @Captor
    private ArgumentCaptor<UUID> uuidCaptor;

    @Captor
    private ArgumentCaptor<Integer> pontosCaptor;

    @Captor
    private ArgumentCaptor<ClassificaoRiscoEnum> riscoCaptorEnum;

    private UUID analiseId;
    private TipoTransacaoEnum tipoTransacao;
    private BigDecimal valorTransacao;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        tipoTransacao = TipoTransacaoEnum.PIX;
        valorTransacao = new BigDecimal("500");
        emListaPermissiva = false;
        emListaRestritiva = false;
    }

    @Test
    @DisplayName("Deve processar análise sem regras")
    void deveProcessarAnaliseSemsRegras() {
        // Arrange
        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of());

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, emListaPermissiva, emListaRestritiva);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(0),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve processar análise com regra de faixa de valor")
    void deveProcessarAnaliseComRegraDeFaixaDeValor() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(50, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, false, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(50),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve processar análise com regra de lista permissiva")
    void deveProcessarAnaliseComRegraDeListaPermissiva() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(100, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, true, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(100),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve processar análise com regra de lista restritiva")
    void deveProcessarAnaliseComRegraDeListaRestritiva() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, false, true),
                new Acao(200, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, false, true);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(200),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve processar análise com múltiplas regras")
    void deveProcessarAnaliseComMultiplasRegras() {
        // Arrange
        List<Regra> regras = List.of(
                new Regra(TipoTransacaoEnum.PIX, new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false), new Acao(50, TipoAcaoEnum.SOMAR)),
                new Regra(TipoTransacaoEnum.TODOS, new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false), new Acao(100, TipoAcaoEnum.SOMAR))
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(regras);

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, true, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(150),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve classificar risco como MEDIO quando pontos entre 400-699")
    void deveClassificarRiscoComoMedioQuandoPontosBaixa() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(500, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, true, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(500),
                argThat(risco -> risco == ClassificaoRiscoEnum.MEDIO)
        );
    }

    @Test
    @DisplayName("Deve classificar risco como ALTO quando pontos >= 700")
    void deveClassificarRiscoComoAltoQuandoPontosAltos() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(800, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, true, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(800),
                argThat(risco -> risco == ClassificaoRiscoEnum.ALTO)
        );
    }

    @Test
    @DisplayName("Deve subtrair pontos quando ação é SUBTRAIR")
    void deveSubtrairPontosQuandoAcaoEhSubtrair() {
        // Arrange
        Regra regraSubtracao = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(new BigDecimal("100"), new BigDecimal("1000"), false, false),
                new Acao(100, TipoAcaoEnum.SUBTRAIR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regraSubtracao));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, false, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(0),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve limitar pontos mínimo a zero")
    void deveLimitarPontosMinimoAZero() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(200, TipoAcaoEnum.SUBTRAIR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, true, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(0),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve ignorar regras quando em lista permissiva é false")
    void deveIgnorarRegrasQuandoEmListaPermissivaEhFalse() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, true, false),
                new Acao(100, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, false, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(0),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve ignorar regras quando em lista restritiva é false")
    void deveIgnorarRegrasQuandoEmListaRestritivaEhFalse() {
        // Arrange
        Regra regra = new Regra(
                TipoTransacaoEnum.PIX,
                new Condicao(BigDecimal.ZERO, BigDecimal.ZERO, false, true),
                new Acao(100, TipoAcaoEnum.SOMAR)
        );

        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of(regra));

        // Act
        useCase.executar(analiseId, tipoTransacao, valorTransacao, false, false);

        // Assert
        verify(produzirRetornoAnaliseRiscoMotor).executar(
                eq(analiseId),
                eq(0),
                argThat(risco -> risco == ClassificaoRiscoEnum.BAIXO)
        );
    }

    @Test
    @DisplayName("Deve buscar regras com TODOS quando busca tipo transação")
    void deveBuscarRegrasComTodos() {
        // Arrange
        when(buscarRegrasComTiposTransacao.executar(anyList())).thenReturn(List.of());

        // Act
        useCase.executar(analiseId, TipoTransacaoEnum.TED, valorTransacao, false, false);

        // Assert
        verify(buscarRegrasComTiposTransacao).executar(
                argThat(lista -> lista.contains(TipoTransacaoEnum.TED) && lista.contains(TipoTransacaoEnum.TODOS))
        );
    }
}
