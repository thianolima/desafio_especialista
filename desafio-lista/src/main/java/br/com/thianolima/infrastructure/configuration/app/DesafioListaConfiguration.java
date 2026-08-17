package br.com.thianolima.infrastructure.configuration.app;

import br.com.thianolima.core.provider.BuscarListaPermissivaRestritiva;
import br.com.thianolima.core.provider.ProduzirRetornoAnaliseRiscoLista;
import br.com.thianolima.core.usecase.ProcessarAnaliseRiscoListaUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DesafioListaConfiguration {

    @Bean
    public ProcessarAnaliseRiscoListaUseCase criarBuscarDadosEmListasUseCase(
            BuscarListaPermissivaRestritiva buscarListaPermissivaRestritiva,
            ProduzirRetornoAnaliseRiscoLista produzirRetornoAnaliseRiscoLista
    ){
        return new ProcessarAnaliseRiscoListaUseCase(
                buscarListaPermissivaRestritiva,
                produzirRetornoAnaliseRiscoLista
        );
    }
}
