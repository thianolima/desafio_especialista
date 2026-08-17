package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("TipoTransacaoEnum Tests")
class TipoTransacaoEnumTest {

    @Test
    @DisplayName("Deve_VerificarConstantes_QuandoEnumEhInstanciado")
    void deveFerificarConstantes() {
        assertThat(TipoTransacaoEnum.values()).hasSize(4)
                .contains(
                        TipoTransacaoEnum.PIX,
                        TipoTransacaoEnum.TED,
                        TipoTransacaoEnum.CARTAO,
                        TipoTransacaoEnum.TODOS
                );
    }

    @Test
    @DisplayName("Deve_RetornarEnumCorreto_QuandoValueOfEhChamado")
    void deveRetornarEnumCorretoQuandoValueOfEhChamado() {
        assertThat(TipoTransacaoEnum.valueOf("PIX"))
                .isEqualTo(TipoTransacaoEnum.PIX);
        assertThat(TipoTransacaoEnum.valueOf("TED"))
                .isEqualTo(TipoTransacaoEnum.TED);
        assertThat(TipoTransacaoEnum.valueOf("CARTAO"))
                .isEqualTo(TipoTransacaoEnum.CARTAO);
        assertThat(TipoTransacaoEnum.valueOf("TODOS"))
                .isEqualTo(TipoTransacaoEnum.TODOS);
    }

    @Test
    @DisplayName("Deve_LancarExcecao_QuandoValueOfRecebePix")
    void deveLancarExcecaoQuandoValueOfRecebePix() {
        assertThatThrownBy(() -> TipoTransacaoEnum.valueOf("INVALIDO"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
