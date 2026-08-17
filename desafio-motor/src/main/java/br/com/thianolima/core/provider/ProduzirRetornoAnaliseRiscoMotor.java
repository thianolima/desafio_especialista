package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.ClassificaoRiscoEnum;

import java.util.UUID;

public interface ProduzirRetornoAnaliseRiscoMotor {
    void executar(UUID analiseId, Integer pontos, ClassificaoRiscoEnum classificaoRisco);
}
