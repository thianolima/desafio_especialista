package br.com.thianolima.entrypoint.api.response;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ErroResponse - Testes Unitários")
class ErroResponseTest {

    private String titulo;
    private int status;
    private String mensagem;
    private LocalDateTime timestamp;

    @BeforeEach
    void setUp() {
        titulo = "Bad Request";
        status = 400;
        mensagem = "Requisição inválida";
        timestamp = LocalDateTime.now();
    }

    @Test
    @DisplayName("Deve criar ErroResponse com todos os parâmetros")
    void deveCriarErroResponseComTodosOsParametros() {
        // Act
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, timestamp);

        // Assert
        assertThat(erro)
                .isNotNull()
                .satisfies(e -> {
                    assertThat(e.titulo()).isEqualTo(titulo);
                    assertThat(e.status()).isEqualTo(status);
                    assertThat(e.mensagem()).isEqualTo(mensagem);
                    assertThat(e.timestamp()).isEqualTo(timestamp);
                });
    }

    @Test
    @DisplayName("Deve acessar titulo via getter")
    void deveAcessarTituloViaGetter() {
        // Arrange
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, timestamp);

        // Act
        String tituloObtido = erro.titulo();

        // Assert
        assertThat(tituloObtido).isEqualTo(titulo);
    }

    @Test
    @DisplayName("Deve acessar status via getter")
    void deveAcessarStatusViaGetter() {
        // Arrange
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, timestamp);

        // Act
        int statusObtido = erro.status();

        // Assert
        assertThat(statusObtido).isEqualTo(status);
    }

    @Test
    @DisplayName("Deve acessar mensagem via getter")
    void deveAcessarMensagemViaGetter() {
        // Arrange
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, timestamp);

        // Act
        String mensagemObtida = erro.mensagem();

        // Assert
        assertThat(mensagemObtida).isEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve acessar timestamp via getter")
    void deveAcessarTimestampViaGetter() {
        // Arrange
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, timestamp);

        // Act
        LocalDateTime timestampObtido = erro.timestamp();

        // Assert
        assertThat(timestampObtido).isEqualTo(timestamp);
    }

    @Test
    @DisplayName("Deve criar ErroResponse via método factory criar")
    void deveCriarErroResponseViaMetodoFactoryCriar() {
        // Act
        ErroResponse erro = ErroResponse.criar(status, titulo, mensagem);

        // Assert
        assertThat(erro)
                .isNotNull()
                .satisfies(e -> {
                    assertThat(e.titulo()).isEqualTo(titulo);
                    assertThat(e.status()).isEqualTo(status);
                    assertThat(e.mensagem()).isEqualTo(mensagem);
                    assertThat(e.timestamp()).isNotNull();
                });
    }

    @Test
    @DisplayName("Deve gerar timestamp automaticamente no método factory")
    void deveGerarTimestampAutomaticamenteNoMetodoFactory() {
        // Arrange
        LocalDateTime antesDeChama = LocalDateTime.now();

        // Act
        ErroResponse erro = ErroResponse.criar(status, titulo, mensagem);

        // Assert
        LocalDateTime depoisDeChamar = LocalDateTime.now();
        assertThat(erro.timestamp()).isNotNull();
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes status HTTP")
    void deveTrabalharComDiferentesStatusHttp() {
        // Arrange
        int[] statusCodes = {400, 401, 403, 404, 500, 502, 503};

        for (int statusCode : statusCodes) {
            // Act
            ErroResponse erro = ErroResponse.criar(statusCode, titulo, mensagem);

            // Assert
            assertThat(erro.status()).isEqualTo(statusCode);
        }
    }

    @Test
    @DisplayName("Deve preservar titulo diferente")
    void devePreservarTituloDiferente() {
        // Arrange
        String outroTitulo = "Unauthorized";

        // Act
        ErroResponse erro = new ErroResponse(outroTitulo, status, mensagem, timestamp);

        // Assert
        assertThat(erro.titulo()).isEqualTo(outroTitulo);
        assertThat(erro.titulo()).isNotEqualTo(titulo);
    }

    @Test
    @DisplayName("Deve preservar mensagem diferente")
    void devePreservarMensagemDiferente() {
        // Arrange
        String outraMensagem = "Acesso não permitido";

        // Act
        ErroResponse erro = new ErroResponse(titulo, status, outraMensagem, timestamp);

        // Assert
        assertThat(erro.mensagem()).isEqualTo(outraMensagem);
        assertThat(erro.mensagem()).isNotEqualTo(mensagem);
    }

    @Test
    @DisplayName("Deve permitir titulo null")
    void devePermitirTituloNull() {
        // Act
        ErroResponse erro = new ErroResponse(null, status, mensagem, timestamp);

        // Assert
        assertThat(erro).isNotNull();
        assertThat(erro.titulo()).isNull();
    }

    @Test
    @DisplayName("Deve permitir mensagem null")
    void devePermitirMensagemNull() {
        // Act
        ErroResponse erro = new ErroResponse(titulo, status, null, timestamp);

        // Assert
        assertThat(erro).isNotNull();
        assertThat(erro.mensagem()).isNull();
    }

    @Test
    @DisplayName("Deve permitir timestamp null")
    void devePermitirTimestampNull() {
        // Act
        ErroResponse erro = new ErroResponse(titulo, status, mensagem, null);

        // Assert
        assertThat(erro).isNotNull();
        assertThat(erro.timestamp()).isNull();
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Arrange
        LocalDateTime timestamp2 = LocalDateTime.now().plusHours(1);

        // Act
        ErroResponse erro1 = new ErroResponse(titulo, status, mensagem, timestamp);
        ErroResponse erro2 = new ErroResponse("Internal Server Error", 500, "Erro interno", timestamp2);

        // Assert
        assertThat(erro1.titulo()).isNotEqualTo(erro2.titulo());
        assertThat(erro1.status()).isNotEqualTo(erro2.status());
        assertThat(erro1.mensagem()).isNotEqualTo(erro2.mensagem());
        assertThat(erro1.timestamp()).isNotEqualTo(erro2.timestamp());
    }

    @Test
    @DisplayName("Deve ser um record imutável")
    void deveSerUmRecordImutavel() {
        // Act
        ErroResponse erro = ErroResponse.criar(status, titulo, mensagem);

        // Assert - Records são imutáveis, então devemos verificar que os valores se mantêm
        assertThat(erro.titulo()).isEqualTo(titulo);
        assertThat(erro.status()).isEqualTo(status);
        assertThat(erro.mensagem()).isEqualTo(mensagem);

        // Não é possível alterar valores após criação (compilador impediria)
        assertThat(erro).isInstanceOf(ErroResponse.class);
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes mensagens de erro")
    void deveTrabalharComDiferentesMensagensDeErro() {
        // Arrange
        String[] mensagens = {
                "Requisição inválida",
                "Não autorizado",
                "Acesso proibido",
                "Recurso não encontrado",
                "Erro interno do servidor"
        };

        for (String msg : mensagens) {
            // Act
            ErroResponse erro = ErroResponse.criar(status, titulo, msg);

            // Assert
            assertThat(erro.mensagem()).isEqualTo(msg);
        }
    }

    @Test
    @DisplayName("Deve trabalhar com diferentes títulos")
    void deveTrabalharComDiferentesTitulos() {
        // Arrange
        String[] titulos = {
                "Bad Request",
                "Unauthorized",
                "Forbidden",
                "Not Found",
                "Internal Server Error"
        };

        for (String tit : titulos) {
            // Act
            ErroResponse erro = ErroResponse.criar(status, tit, mensagem);

            // Assert
            assertThat(erro.titulo()).isEqualTo(tit);
        }
    }

    @Test
    @DisplayName("Deve criar múltiplas instâncias com valores distintos")
    void deveCriarMultiplasInstanciasComValoresDistintos() {
        // Act
        ErroResponse erro1 = ErroResponse.criar(400, "Bad Request", "Erro 1");
        ErroResponse erro2 = ErroResponse.criar(401, "Unauthorized", "Erro 2");
        ErroResponse erro3 = ErroResponse.criar(500, "Internal Server Error", "Erro 3");

        // Assert
        assertThat(erro1.status()).isEqualTo(400);
        assertThat(erro2.status()).isEqualTo(401);
        assertThat(erro3.status()).isEqualTo(500);

        assertThat(erro1.titulo()).isEqualTo("Bad Request");
        assertThat(erro2.titulo()).isEqualTo("Unauthorized");
        assertThat(erro3.titulo()).isEqualTo("Internal Server Error");
    }
}
