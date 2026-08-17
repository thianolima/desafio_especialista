package br.com.thianolima.core.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("ClassificaoRiscoEnum Tests")
class ClassificaoRiscoEnumTest {

    @Test
    @DisplayName("Deve_VerificarConstantes_QuandoEnumEhInstanciado")
    void deveVerificarConstantes() {
        assertThat(ClassificaoRiscoEnum.values()).hasSize(3)
                .contains(
                        ClassificaoRiscoEnum.BAIXO,
                        ClassificaoRiscoEnum.MEDIO,
                        ClassificaoRiscoEnum.ALTO
                );
    }

    @Test
    @DisplayName("Deve_RetornarTrue_QuandoScorePertenceAFaixaBaixo")
    void deveRetornarTrueQuandoScorePertenceAFaixaBaixo() {
        assertThat(ClassificaoRiscoEnum.BAIXO.pertence(0)).isTrue();
        assertThat(ClassificaoRiscoEnum.BAIXO.pertence(199)).isTrue();
        assertThat(ClassificaoRiscoEnum.BAIXO.pertence(399)).isTrue();
    }

    @Test
    @DisplayName("Deve_RetornarTrue_QuandoScorePertenceAFaixaMedio")
    void deveRetornarTrueQuandoScorePertenceAFaixaMedio() {
        assertThat(ClassificaoRiscoEnum.MEDIO.pertence(400)).isTrue();
        assertThat(ClassificaoRiscoEnum.MEDIO.pertence(550)).isTrue();
        assertThat(ClassificaoRiscoEnum.MEDIO.pertence(699)).isTrue();
    }

    @Test
    @DisplayName("Deve_RetornarTrue_QuandoScorePertenceAFaixaAlto")
    void deveRetornarTrueQuandoScorePertenceAFaixaAlto() {
        assertThat(ClassificaoRiscoEnum.ALTO.pertence(700)).isTrue();
        assertThat(ClassificaoRiscoEnum.ALTO.pertence(1000)).isTrue();
        assertThat(ClassificaoRiscoEnum.ALTO.pertence(Integer.MAX_VALUE)).isTrue();
    }

    @Test
    @DisplayName("Deve_RetornarFalse_QuandoScoreNaoPertenceAFaixa")
    void deveRetornarFalseQuandoScoreNaoPertenceAFaixa() {
        assertThat(ClassificaoRiscoEnum.BAIXO.pertence(400)).isFalse();
        assertThat(ClassificaoRiscoEnum.MEDIO.pertence(399)).isFalse();
        assertThat(ClassificaoRiscoEnum.MEDIO.pertence(700)).isFalse();
        assertThat(ClassificaoRiscoEnum.ALTO.pertence(699)).isFalse();
    }
}
