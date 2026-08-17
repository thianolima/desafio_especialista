package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.ListaPermissivaRestritiva;
import br.com.thianolima.core.model.TipoListaEnum;
import br.com.thianolima.core.provider.BuscarListaPermissivaRestritiva;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoLista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProcessarAnaliseRiscoListaUseCase - Testes Unitários")
class ProcessarAnaliseRiscoListaUseCaseTest {

    @Mock
    private BuscarListaPermissivaRestritiva buscarListaPermissivaRestritiva;

    @Mock
    private ProduzirRetornoAnaliseRiscoLista produzirRetornoAnaliseRiscoLista;

    private ProcessarAnaliseRiscoListaUseCase useCase;
    private UUID analiseId;
    private String cpf;
    private String ip;
    private UUID deviceId;

    @BeforeEach
    void setUp() {
        useCase = new ProcessarAnaliseRiscoListaUseCase(
                buscarListaPermissivaRestritiva,
                produzirRetornoAnaliseRiscoLista
        );

        analiseId = UUID.randomUUID();
        cpf = "12345678900";
        ip = "192.168.1.1";
        deviceId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve executar com sucesso quando encontra listas permissiva e restritiva")
    void deveExecutarComSucessoQuandoEncontraListasPermissivaERestritiva() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        listas.add(new ListaPermissivaRestritiva("CPF#" + cpf, TipoListaEnum.PERMISSIVA));
        listas.add(new ListaPermissivaRestritiva("CPF#" + cpf, TipoListaEnum.RESTRITIVA));
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(buscarListaPermissivaRestritiva, times(1)).executar(cpf, ip, deviceId);
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(analiseId, true, true);
    }

    @Test
    @DisplayName("Deve executar quando encontra apenas lista permissiva")
    void deveExecutarQuandoEncontraApenasListaPermissiva() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        listas.add(new ListaPermissivaRestritiva("CPF#" + cpf, TipoListaEnum.PERMISSIVA));
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(analiseId, true, false);
    }

    @Test
    @DisplayName("Deve executar quando encontra apenas lista restritiva")
    void deveExecutarQuandoEncontraApenasListaRestritiva() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        listas.add(new ListaPermissivaRestritiva("CPF#" + cpf, TipoListaEnum.RESTRITIVA));
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(analiseId, false, true);
    }

    @Test
    @DisplayName("Deve executar quando não encontra nenhuma lista")
    void deveExecutarQuandoNaoEncontraNenhumaLista() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(analiseId, false, false);
    }

    @Test
    @DisplayName("Deve chamar buscar com parâmetros corretos")
    void deveCharmarBuscarComParametrosCorretos() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        ArgumentCaptor<String> cpfCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> ipCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<UUID> deviceIdCaptor = ArgumentCaptor.forClass(UUID.class);

        verify(buscarListaPermissivaRestritiva).executar(
                cpfCaptor.capture(),
                ipCaptor.capture(),
                deviceIdCaptor.capture()
        );

        assertThat(cpfCaptor.getValue()).isEqualTo(cpf);
        assertThat(ipCaptor.getValue()).isEqualTo(ip);
        assertThat(deviceIdCaptor.getValue()).isEqualTo(deviceId);
    }

    @Test
    @DisplayName("Deve chamar produzir com analiseId correto")
    void deveCharmarProduzirComAnaliseIdCorreto() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(anyString(), anyString(), any(UUID.class)))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        ArgumentCaptor<UUID> analiseIdCaptor = ArgumentCaptor.forClass(UUID.class);
        verify(produzirRetornoAnaliseRiscoLista).executar(
                analiseIdCaptor.capture(),
                anyBoolean(),
                anyBoolean()
        );

        assertThat(analiseIdCaptor.getValue()).isEqualTo(analiseId);
    }

    @Test
    @DisplayName("Deve procesar múltiplas listas do mesmo tipo")
    void deveProcessarMultiplasListasDoMesmoTipo() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        listas.add(new ListaPermissivaRestritiva("CPF#" + cpf, TipoListaEnum.PERMISSIVA));
        listas.add(new ListaPermissivaRestritiva("IP#" + ip, TipoListaEnum.PERMISSIVA));
        listas.add(new ListaPermissivaRestritiva("DEVICE#device123", TipoListaEnum.PERMISSIVA));
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(analiseId, true, false);
    }

    @Test
    @DisplayName("Deve processar lista vazia")
    void deveProcessarListaVazia() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista).executar(analiseId, false, false);
    }

    @Test
    @DisplayName("Deve processar com diferentes UUIDs de análise")
    void deveProcessarComDiferentesUuidsDeAnalise() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(anyString(), anyString(), any(UUID.class)))
                .thenReturn(listas);

        UUID analiseId1 = UUID.randomUUID();
        UUID analiseId2 = UUID.randomUUID();

        // Act
        useCase.executar(analiseId1, cpf, ip, deviceId);
        useCase.executar(analiseId2, cpf, ip, deviceId);

        // Assert
        ArgumentCaptor<UUID> analiseIdCaptor = ArgumentCaptor.forClass(UUID.class);
        verify(produzirRetornoAnaliseRiscoLista, times(2)).executar(
                analiseIdCaptor.capture(),
                anyBoolean(),
                anyBoolean()
        );

        assertThat(analiseIdCaptor.getAllValues()).contains(analiseId1, analiseId2);
    }

    @Test
    @DisplayName("Deve processar com múltiplas combinações de listas")
    void deveProcessarComMultiplasCombinacoesDeListas() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        listas.add(new ListaPermissivaRestritiva("CPF#12345678900", TipoListaEnum.PERMISSIVA));
        listas.add(new ListaPermissivaRestritiva("CPF#12345678900", TipoListaEnum.RESTRITIVA));
        listas.add(new ListaPermissivaRestritiva("IP#192.168.1.1", TipoListaEnum.PERMISSIVA));
        
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista).executar(analiseId, true, true);
    }

    @Test
    @DisplayName("Deve lançar exceção quando produzir falha")
    void deveLancarExcecaoQuandoProduzirFalha() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);
        doThrow(new RuntimeException("Erro ao produzir retorno"))
                .when(produzirRetornoAnaliseRiscoLista)
                .executar(any(UUID.class), anyBoolean(), anyBoolean());

        // Act & Assert
        assertThatThrownBy(() ->
                useCase.executar(analiseId, cpf, ip, deviceId)
        ).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Deve chamar produzir exatamente uma vez por execução")
    void deveCharmarProduzirExatamenteUmaVezPorExecucao() {
        // Arrange
        List<ListaPermissivaRestritiva> listas = new ArrayList<>();
        when(buscarListaPermissivaRestritiva.executar(cpf, ip, deviceId))
                .thenReturn(listas);

        // Act
        useCase.executar(analiseId, cpf, ip, deviceId);

        // Assert
        verify(produzirRetornoAnaliseRiscoLista, times(1)).executar(
                any(UUID.class),
                anyBoolean(),
                anyBoolean()
        );
    }
}
