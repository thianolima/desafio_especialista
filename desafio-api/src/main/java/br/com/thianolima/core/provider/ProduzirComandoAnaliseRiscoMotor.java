package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.TipoTransacaoEnum;

import java.math.BigDecimal;

public interface ProduzirComandoAnaliseRiscoMotor {

    void executar(AnaliseRisco analiseRisco);
}
