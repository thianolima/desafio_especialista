package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.ClassificaoRiscoEnum;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("AnaliseRiscoEntity - Testes Unitários")
class AnaliseRiscoEntityTest {

    private UUID analiseId;
    private String traceId;
    private String spanId;
    private String cpf;
    private String ip;
    private UUID deviceId;
    private TipoTransacaoEnum tipoTransacao;
    private BigDecimal valorTransacao;
    private Boolean emListaPermissiva;
    private Boolean emListaRestritiva;
    private ClassificaoRiscoEnum classificaoRisco;
    private Integer pontos;
    private SituacaoAnaliseRiscoEnum situacao;
    private Instant dataHoraEvento;
    private Long expiracao;

    @BeforeEach
    void setUp() {
        analiseId = UUID.randomUUID();
        traceId = "trace-123";
        spanId = "span-456";
        cpf = "12345678900";
        ip = "192.168.1.1";
        deviceId = UUID.randomUUID();
        tipoTransacao = TipoTransacaoEnum.PIX;
        valorTransacao = new BigDecimal("100.00");
        emListaPermissiva = false;
        emListaRestritiva = false;
        classificaoRisco = ClassificaoRiscoEnum.BAIXO;
        pontos = 30;
        situacao = SituacaoAnaliseRiscoEnum.RECEBIDA;
        dataHoraEvento = Instant.now();
    }

    @Test
    @DisplayName("Deve criar AnaliseRiscoEntity com construtor padrão")
    void devesCriarComConstrutorPadrao() {
        // Act
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity();

        // Assert
        assertThat(entity).isNotNull();
    }

    @Test
    @DisplayName("Deve criar AnaliseRiscoEntity com todos os parâmetros")
    void deveCriarComTodosParametros() {
        // Act
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity(
                analiseId,
                traceId,
                spanId,
                cpf,
                ip,
                deviceId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva,
                classificaoRisco,
                pontos,
                situacao,
                dataHoraEvento,
                expiracao
        );

        // Assert
        assertThat(entity).isNotNull();
        assertThat(entity.getAnaliseId()).isEqualTo(analiseId);
        assertThat(entity.getTraceId()).isEqualTo(traceId);
        assertThat(entity.getSpanId()).isEqualTo(spanId);
        assertThat(entity.getCpf()).isEqualTo(cpf);
        assertThat(entity.getIp()).isEqualTo(ip);
        assertThat(entity.getDeviceId()).isEqualTo(deviceId);
        assertThat(entity.getTipoTransacao()).isEqualTo(tipoTransacao);
        assertThat(entity.getValorTransacao()).isEqualTo(valorTransacao);
        assertThat(entity.getEmListaPermissiva()).isEqualTo(emListaPermissiva);
        assertThat(entity.getEmListaRestritiva()).isEqualTo(emListaRestritiva);
        assertThat(entity.getClassificaoRisco()).isEqualTo(classificaoRisco);
        assertThat(entity.getPontos()).isEqualTo(pontos);
        assertThat(entity.getSituacao()).isEqualTo(situacao);
        assertThat(entity.getDataHoraEvento()).isEqualTo(dataHoraEvento);
    }

    @Test
    @DisplayName("Deve mapear AnaliseRisco para AnaliseRiscoEntity via construtor")
    void deveMapearAnaliseRiscoParaEntity() {
        // Arrange
        AnaliseRisco modelo = criarAnaliseRisco();

        // Act
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity(modelo);

        // Assert
        assertThat(entity.getAnaliseId()).isEqualTo(modelo.getAnaliseId());
        assertThat(entity.getTraceId()).isEqualTo(modelo.getTraceId());
        assertThat(entity.getSpanId()).isEqualTo(modelo.getSpanId());
        assertThat(entity.getCpf()).isEqualTo(modelo.getCpf());
        assertThat(entity.getIp()).isEqualTo(modelo.getIp());
        assertThat(entity.getDeviceId()).isEqualTo(modelo.getDeviceId());
        assertThat(entity.getTipoTransacao()).isEqualTo(modelo.getTipoTransacao());
        assertThat(entity.getValorTransacao()).isEqualTo(modelo.getValorTransacao());
        assertThat(entity.getEmListaPermissiva()).isEqualTo(modelo.getEmListaPermissiva());
        assertThat(entity.getEmListaRestritiva()).isEqualTo(modelo.getEmListaRestritiva());
        assertThat(entity.getClassificaoRisco()).isEqualTo(modelo.getClassificaoRisco());
        assertThat(entity.getPontos()).isEqualTo(modelo.getPontos());
        assertThat(entity.getSituacao()).isEqualTo(modelo.getSituacao());
        assertThat(entity.getDataHoraEvento()).isEqualTo(modelo.getDataHoraEvento());
    }

    @Test
    @DisplayName("Deve converter AnaliseRiscoEntity para AnaliseRisco via toModel")
    void deveConverterEntityParaModelo() {
        // Arrange
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity(
                analiseId,
                traceId,
                spanId,
                cpf,
                ip,
                deviceId,
                tipoTransacao,
                valorTransacao,
                emListaPermissiva,
                emListaRestritiva,
                classificaoRisco,
                pontos,
                situacao,
                dataHoraEvento,
                expiracao
        );

        // Act
        AnaliseRisco modelo = entity.toModel();

        // Assert
        assertThat(modelo).isNotNull();
        assertThat(modelo.getAnaliseId()).isEqualTo(analiseId);
        assertThat(modelo.getTraceId()).isEqualTo(traceId);
        assertThat(modelo.getSpanId()).isEqualTo(spanId);
        assertThat(modelo.getCpf()).isEqualTo(cpf);
        assertThat(modelo.getIp()).isEqualTo(ip);
        assertThat(modelo.getDeviceId()).isEqualTo(deviceId);
        assertThat(modelo.getTipoTransacao()).isEqualTo(tipoTransacao);
        assertThat(modelo.getValorTransacao()).isEqualTo(valorTransacao);
        assertThat(modelo.getEmListaPermissiva()).isEqualTo(emListaPermissiva);
        assertThat(modelo.getEmListaRestritiva()).isEqualTo(emListaRestritiva);
        assertThat(modelo.getClassificaoRisco()).isEqualTo(classificaoRisco);
        assertThat(modelo.getPontos()).isEqualTo(pontos);
        assertThat(modelo.getSituacao()).isEqualTo(situacao);
        assertThat(modelo.getDataHoraEvento()).isEqualTo(dataHoraEvento);
    }

    @Test
    @DisplayName("Deve fazer conversão bidirecional sem perda de dados")
    void deveConverterBidirecionalSemPerdaDados() {
        // Arrange
        AnaliseRisco modeloOriginal = criarAnaliseRisco();

        // Act
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity(modeloOriginal);
        AnaliseRisco modeloRecuperado = entity.toModel();

        // Assert
        assertThat(modeloRecuperado.getAnaliseId()).isEqualTo(modeloOriginal.getAnaliseId());
        assertThat(modeloRecuperado.getTraceId()).isEqualTo(modeloOriginal.getTraceId());
        assertThat(modeloRecuperado.getSpanId()).isEqualTo(modeloOriginal.getSpanId());
        assertThat(modeloRecuperado.getCpf()).isEqualTo(modeloOriginal.getCpf());
        assertThat(modeloRecuperado.getIp()).isEqualTo(modeloOriginal.getIp());
        assertThat(modeloRecuperado.getDeviceId()).isEqualTo(modeloOriginal.getDeviceId());
        assertThat(modeloRecuperado.getTipoTransacao()).isEqualTo(modeloOriginal.getTipoTransacao());
        assertThat(modeloRecuperado.getValorTransacao()).isEqualTo(modeloOriginal.getValorTransacao());
        assertThat(modeloRecuperado.getEmListaPermissiva()).isEqualTo(modeloOriginal.getEmListaPermissiva());
        assertThat(modeloRecuperado.getEmListaRestritiva()).isEqualTo(modeloOriginal.getEmListaRestritiva());
        assertThat(modeloRecuperado.getClassificaoRisco()).isEqualTo(modeloOriginal.getClassificaoRisco());
        assertThat(modeloRecuperado.getPontos()).isEqualTo(modeloOriginal.getPontos());
        assertThat(modeloRecuperado.getSituacao()).isEqualTo(modeloOriginal.getSituacao());
        assertThat(modeloRecuperado.getDataHoraEvento()).isEqualTo(modeloOriginal.getDataHoraEvento());
    }

    @Test
    @DisplayName("Deve mapear valores nulos corretamente")
    void deveMapearValoresNulosCorretamente() {
        // Arrange
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity();
        entity.setAnaliseId(analiseId);
        entity.setClassificaoRisco(null);
        entity.setPontos(null);
        entity.setEmListaPermissiva(null);

        // Act
        AnaliseRisco modelo = entity.toModel();

        // Assert
        assertThat(modelo.getClassificaoRisco()).isNull();
        assertThat(modelo.getPontos()).isNull();
        assertThat(modelo.getEmListaPermissiva()).isNull();
    }

    @Test
    @DisplayName("Deve preservar todos os tipos de dados no mapeamento")
    void devePreservarTodosTiposDadosNoMapeamento() {
        // Arrange
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity(
                analiseId,
                traceId,
                spanId,
                cpf,
                ip,
                deviceId,
                TipoTransacaoEnum.TED,
                new BigDecimal("5000.99"),
                true,
                false,
                ClassificaoRiscoEnum.ALTO,
                90,
                SituacaoAnaliseRiscoEnum.REPROVADA,
                dataHoraEvento,
                expiracao
        );

        // Act
        AnaliseRisco modelo = entity.toModel();

        // Assert
        assertThat(modelo.getTipoTransacao()).isEqualTo(TipoTransacaoEnum.TED);
        assertThat(modelo.getValorTransacao()).isEqualByComparingTo(new BigDecimal("5000.99"));
        assertThat(modelo.getEmListaPermissiva()).isTrue();
        assertThat(modelo.getEmListaRestritiva()).isFalse();
        assertThat(modelo.getClassificaoRisco()).isEqualTo(ClassificaoRiscoEnum.ALTO);
        assertThat(modelo.getPontos()).isEqualTo(90);
        assertThat(modelo.getSituacao()).isEqualTo(SituacaoAnaliseRiscoEnum.REPROVADA);
    }

    @Test
    @DisplayName("Deve possibilitar leitura e escrita via getters e setters")
    void devePossibilitarLeituraEEscritaViaGettersSetters() {
        // Arrange
        AnaliseRiscoEntity entity = new AnaliseRiscoEntity();

        // Act
        entity.setAnaliseId(analiseId);
        entity.setTraceId(traceId);
        entity.setSpanId(spanId);
        entity.setCpf(cpf);
        entity.setIp(ip);
        entity.setDeviceId(deviceId);
        entity.setTipoTransacao(tipoTransacao);
        entity.setValorTransacao(valorTransacao);
        entity.setEmListaPermissiva(emListaPermissiva);
        entity.setEmListaRestritiva(emListaRestritiva);
        entity.setClassificaoRisco(classificaoRisco);
        entity.setPontos(pontos);
        entity.setSituacao(situacao);
        entity.setDataHoraEvento(dataHoraEvento);

        // Assert
        assertThat(entity.getAnaliseId()).isEqualTo(analiseId);
        assertThat(entity.getTraceId()).isEqualTo(traceId);
        assertThat(entity.getSpanId()).isEqualTo(spanId);
        assertThat(entity.getCpf()).isEqualTo(cpf);
        assertThat(entity.getIp()).isEqualTo(ip);
        assertThat(entity.getDeviceId()).isEqualTo(deviceId);
        assertThat(entity.getTipoTransacao()).isEqualTo(tipoTransacao);
        assertThat(entity.getValorTransacao()).isEqualTo(valorTransacao);
        assertThat(entity.getEmListaPermissiva()).isEqualTo(emListaPermissiva);
        assertThat(entity.getEmListaRestritiva()).isEqualTo(emListaRestritiva);
        assertThat(entity.getClassificaoRisco()).isEqualTo(classificaoRisco);
        assertThat(entity.getPontos()).isEqualTo(pontos);
        assertThat(entity.getSituacao()).isEqualTo(situacao);
        assertThat(entity.getDataHoraEvento()).isEqualTo(dataHoraEvento);
    }

    private AnaliseRisco criarAnaliseRisco() {
        AnaliseRisco analiseRisco = new AnaliseRisco(
                traceId,
                spanId,
                cpf,
                ip,
                deviceId,
                tipoTransacao,
                valorTransacao
        );
        analiseRisco.setAnaliseId(analiseId);
        analiseRisco.setEmListaPermissiva(emListaPermissiva);
        analiseRisco.setEmListaRestritiva(emListaRestritiva);
        analiseRisco.setClassificaoRisco(classificaoRisco);
        analiseRisco.setPontos(pontos);
        analiseRisco.setSituacao(situacao);
        analiseRisco.setDataHoraEvento(dataHoraEvento);
        return analiseRisco;
    }
}
