package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

@DisplayName("AnaliseRisco Tests")
class AnaliseRiscoTest {

    @Test
    @DisplayName("Deve_CriarAnaliseRisco_ComConstrutorArgumetizado")
    void deveCriarAnaliseRiscoComConstrutorArgumetizado() {
        UUID deviceId = UUID.randomUUID();
        String cpf = "12345678900";
        String ip = "192.168.1.1";
        String traceId = "trace123";
        String spanId = "span123";
        BigDecimal valor = new BigDecimal("100.00");

        AnaliseRisco analise = new AnaliseRisco(
                traceId,
                spanId,
                cpf,
                ip,
                deviceId,
                TipoTransacaoEnum.PIX,
                valor
        );

        assertThat(analise)
                .isNotNull()
                .satisfies(a -> {
                    assertThat(a.getAnaliseId()).isNotNull();
                    assertThat(a.getTraceId()).isEqualTo(traceId);
                    assertThat(a.getSpanId()).isEqualTo(spanId);
                    assertThat(a.getCpf()).isEqualTo(cpf);
                    assertThat(a.getIp()).isEqualTo(ip);
                    assertThat(a.getDeviceId()).isEqualTo(deviceId);
                    assertThat(a.getTipoTransacao()).isEqualTo(TipoTransacaoEnum.PIX);
                    assertThat(a.getValorTransacao()).isEqualTo(valor);
                    assertThat(a.getDataHoraEvento()).isNotNull();
                });
    }

    @Test
    @DisplayName("Deve_GerarUUIDAutomaticamente_QuandoAnaliseRiscoEhCriada")
    void deveGerarUUIDAutomaticamenteQuandoAnaliseRiscoEhCriada() {
        AnaliseRisco analise1 = new AnaliseRisco(
                "trace1",
                "span1",
                "12345678900",
                "192.168.1.1",
                UUID.randomUUID(),
                TipoTransacaoEnum.PIX,
                new BigDecimal("100.00")
        );

        AnaliseRisco analise2 = new AnaliseRisco(
                "trace2",
                "span2",
                "98765432100",
                "192.168.1.2",
                UUID.randomUUID(),
                TipoTransacaoEnum.TED,
                new BigDecimal("200.00")
        );

        assertThat(analise1.getAnaliseId())
                .isNotNull()
                .isNotEqualTo(analise2.getAnaliseId());
    }

    @Test
    @DisplayName("Deve_AtualizarCampos_QuandoSettersEhChamado")
    void deveAtualizarCamposQuandoSettersEhChamado() {
        AnaliseRisco analise = new AnaliseRisco(
                "trace1",
                "span1",
                "12345678900",
                "192.168.1.1",
                UUID.randomUUID(),
                TipoTransacaoEnum.PIX,
                new BigDecimal("100.00")
        );

        assertThat(analise.getEmListaPermissiva()).isNull();
        analise.setEmListaPermissiva(true);
        assertThat(analise.getEmListaPermissiva()).isTrue();

        assertThat(analise.getClassificaoRisco()).isNull();
        analise.setClassificaoRisco(ClassificaoRiscoEnum.ALTO);
        assertThat(analise.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.ALTO);

        analise.setSituacao(SituacaoAnaliseRiscoEnum.APROVADA);
        assertThat(analise.getSituacao()).isEqualTo(SituacaoAnaliseRiscoEnum.APROVADA);
    }

    @Test
    @DisplayName("Deve_CriarAnaliseRisco_ComConstrutorVazio")
    void deveCriarAnaliseRiscoComConstrutorVazio() {
        AnaliseRisco analise = new AnaliseRisco();

        assertThat(analise).isNotNull();
        assertThat(analise.getAnaliseId()).isNull();
        assertThat(analise.getCpf()).isNull();
    }

    @Test
    @DisplayName("Deve_CriarAnaliseRisco_ComConstrutorCompleto")
    void deveCriarAnaliseRiscoComConstrutorCompleto() {
        UUID analiseId = UUID.randomUUID();
        UUID deviceId = UUID.randomUUID();
        Instant agora = Instant.now();

        AnaliseRisco analise = new AnaliseRisco(
                analiseId,
                "trace123",
                "span123",
                "12345678900",
                "192.168.1.1",
                deviceId,
                TipoTransacaoEnum.CARTAO,
                new BigDecimal("500.00"),
                true,
                false,
                ClassificaoRiscoEnum.MEDIO,
                450,
                SituacaoAnaliseRiscoEnum.APROVADA,
                agora
        );

        assertThat(analise)
                .satisfies(a -> {
                    assertThat(a.getAnaliseId()).isEqualTo(analiseId);
                    assertThat(a.getEmListaPermissiva()).isTrue();
                    assertThat(a.getEmListaRestritiva()).isFalse();
                    assertThat(a.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.MEDIO);
                    assertThat(a.getPontos()).isEqualTo(450);
                    assertThat(a.getSituacao()).isEqualTo(SituacaoAnaliseRiscoEnum.APROVADA);
                });
    }
}
