package br.com.thianolima.core.model;

import br.com.thianolima.core.exception.ListaPermissivaRestritivaInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ListaPermissivaRestritiva - Testes Unitários")
class ListaPermissivaRestritivaTest {

    private String idValido;
    private TipoListaEnum tipoListaPermissiva;

    @BeforeEach
    void setUp() {
        idValido = "CPF#12345678900";
        tipoListaPermissiva = TipoListaEnum.PERMISSIVA;
    }

    private void executarValidarValorId(ListaPermissivaRestritiva lista) {
        try {
            Method method = ListaPermissivaRestritiva.class.getDeclaredMethod("validarValorId");
            method.setAccessible(true);
            method.invoke(lista);
        } catch (InvocationTargetException exception) {
            if (exception.getCause() instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            throw new RuntimeException(exception.getCause());
        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Test
    @DisplayName("Deve criar ListaPermissivaRestritiva com sucesso")
    void deveCriarListaPermissivaRestritivaComSucesso() {
        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );

        // Assert
        assertThat(lista).isNotNull();
        assertThat(lista.getId()).isEqualTo(idValido);
        assertThat(lista.getTipoLista()).isEqualTo(tipoListaPermissiva);
    }

    @Test
    @DisplayName("Deve acessar id via getter")
    void deveAcessarIdViaGetter() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );

        // Act
        String idObtido = lista.getId();

        // Assert
        assertThat(idObtido).isEqualTo(idValido);
    }

    @Test
    @DisplayName("Deve acessar tipoLista via getter")
    void deveAcessarTipoListaViaGetter() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );

        // Act
        TipoListaEnum tipoObtido = lista.getTipoLista();

        // Assert
        assertThat(tipoObtido).isEqualTo(tipoListaPermissiva);
    }

    @Test
    @DisplayName("Deve lançar exceção quando id é null")
    void deveLancarExcecaoQuandoIdEhNull() {
        // Act & Assert
        assertThatThrownBy(() ->
                new ListaPermissivaRestritiva(null, tipoListaPermissiva)
        ).isInstanceOf(ListaPermissivaRestritivaInvalidaException.class)
         .hasMessage("O tipo de transação não pode ser nulo.");
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipoLista é null")
    void deveLancarExcecaoQuandoTipoListaEhNull() {
        // Act & Assert
        assertThatThrownBy(() ->
                new ListaPermissivaRestritiva(idValido, null)
        ).isInstanceOf(ListaPermissivaRestritivaInvalidaException.class)
         .hasMessage("A condição da regra não podem ser nula.");
    }

    @Test
    @DisplayName("Deve trabalhar com tipo lista PERMISSIVA")
    void deveTrabalharComTipoListaPermissiva() {
        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                TipoListaEnum.PERMISSIVA
        );

        // Assert
        assertThat(lista.getTipoLista()).isEqualTo(TipoListaEnum.PERMISSIVA);
    }

    @Test
    @DisplayName("Deve trabalhar com tipo lista RESTRITIVA")
    void deveTrabalharComTipoListaRestritiva() {
        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                TipoListaEnum.RESTRITIVA
        );

        // Assert
        assertThat(lista.getTipoLista()).isEqualTo(TipoListaEnum.RESTRITIVA);
    }

    @Test
    @DisplayName("Deve permitir setter para id")
    void devePermitirSetterParaId() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );
        String novoId = "IP#192.168.1.1";

        // Act
        lista.setId(novoId);

        // Assert
        assertThat(lista.getId()).isEqualTo(novoId);
    }

    @Test
    @DisplayName("Deve permitir setter para tipoLista")
    void devePermitirSetterParaTipoLista() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );

        // Act
        lista.setTipoLista(TipoListaEnum.RESTRITIVA);

        // Assert
        assertThat(lista.getTipoLista()).isEqualTo(TipoListaEnum.RESTRITIVA);
    }

    @Test
    @DisplayName("Deve trabalhar com ID formato CPF")
    void deveTrabalharComIdFormatoCpf() {
        // Arrange
        String idCpf = "CPF#12345678900";

        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idCpf,
                tipoListaPermissiva
        );

        // Assert
        assertThat(lista.getId()).isEqualTo(idCpf);
    }

    @Test
    @DisplayName("Deve trabalhar com ID formato IP")
    void deveTrabalharComIdFormatoIp() {
        // Arrange
        String idIp = "IP#192.168.1.1";

        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idIp,
                tipoListaPermissiva
        );

        // Assert
        assertThat(lista.getId()).isEqualTo(idIp);
    }

    @Test
    @DisplayName("Deve trabalhar com ID formato DEVICE")
    void deveTrabalharComIdFormatoDevice() {
        // Arrange
        String idDevice = "DEVICE#550e8400e29b41d4";

        // Act
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idDevice,
                tipoListaPermissiva
        );

        // Assert
        assertThat(lista.getId()).isEqualTo(idDevice);
    }

    @Test
    @DisplayName("Deve manter independência entre múltiplas instâncias")
    void deveMantterIndependenciaEntreMúltiplasInstâncias() {
        // Act
        ListaPermissivaRestritiva lista1 = new ListaPermissivaRestritiva(
                "CPF#12345678900",
                TipoListaEnum.PERMISSIVA
        );
        ListaPermissivaRestritiva lista2 = new ListaPermissivaRestritiva(
                "IP#192.168.1.1",
                TipoListaEnum.RESTRITIVA
        );

        // Assert
        assertThat(lista1.getId()).isNotEqualTo(lista2.getId());
        assertThat(lista1.getTipoLista()).isNotEqualTo(lista2.getTipoLista());
    }

    @Test
    @DisplayName("Deve alterar id via setter e manter tipo")
    void deveAlterarIdViaSetterEMantterTipo() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );
        String novoId = "IP#10.0.0.1";

        // Act
        lista.setId(novoId);

        // Assert
        assertThat(lista.getId()).isEqualTo(novoId);
        assertThat(lista.getTipoLista()).isEqualTo(tipoListaPermissiva);
    }

    @Test
    @DisplayName("Deve alterar tipo via setter e manter id")
    void deveAlterarTipoViaSetterEManterId() {
        // Arrange
        ListaPermissivaRestritiva lista = new ListaPermissivaRestritiva(
                idValido,
                tipoListaPermissiva
        );

        // Act
        lista.setTipoLista(TipoListaEnum.RESTRITIVA);

        // Assert
        assertThat(lista.getId()).isEqualTo(idValido);
        assertThat(lista.getTipoLista()).isEqualTo(TipoListaEnum.RESTRITIVA);
    }
}
