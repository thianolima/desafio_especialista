package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("SituacaoAnaliseRiscoEnum Tests")
class SituacaoAnaliseRiscoEnumTest {

    @Test
    @DisplayName("Deve_VerificarConstantes_QuandoEnumEhInstanciado")
    void deveVerificarConstantes() {
        assertThat(SituacaoAnaliseRiscoEnum.values()).hasSize(5)
                .contains(
                        SituacaoAnaliseRiscoEnum.RECEBIDA,
                        SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA,
                        SituacaoAnaliseRiscoEnum.MOTOR_PROCESSADO,
                        SituacaoAnaliseRiscoEnum.APROVADA,
                        SituacaoAnaliseRiscoEnum.REPROVADA
                );
    }

    @Test
    @DisplayName("Deve_RetornarEnumCorreto_QuandoValueOfEhChamado")
    void deveRetornarEnumCorretoQuandoValueOfEhChamado() {
        assertThat(SituacaoAnaliseRiscoEnum.valueOf("RECEBIDA"))
                .isEqualTo(SituacaoAnaliseRiscoEnum.RECEBIDA);
        assertThat(SituacaoAnaliseRiscoEnum.valueOf("LISTA_PROCESSADA"))
                .isEqualTo(SituacaoAnaliseRiscoEnum.LISTA_PROCESSADA);
        assertThat(SituacaoAnaliseRiscoEnum.valueOf("MOTOR_PROCESSADO"))
                .isEqualTo(SituacaoAnaliseRiscoEnum.MOTOR_PROCESSADO);
        assertThat(SituacaoAnaliseRiscoEnum.valueOf("APROVADA"))
                .isEqualTo(SituacaoAnaliseRiscoEnum.APROVADA);
        assertThat(SituacaoAnaliseRiscoEnum.valueOf("REPROVADA"))
                .isEqualTo(SituacaoAnaliseRiscoEnum.REPROVADA);
    }

    @Test
    @DisplayName("Deve_LancarExcecao_QuandoValueOfRecebePalavraInvalida")
    void deveLancarExcecaoQuandoValueOfRecebePalavraInvalida() {
        assertThatThrownBy(() -> SituacaoAnaliseRiscoEnum.valueOf("INVALIDO"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
