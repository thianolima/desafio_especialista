package br.com.thianolima.core.provider;

import java.util.UUID;

public interface ProduzirRetornoAnaliseRiscoLista {
    void executar(UUID analiseId, Boolean emListaPermissiva, Boolean emListaRestritiva);
}
