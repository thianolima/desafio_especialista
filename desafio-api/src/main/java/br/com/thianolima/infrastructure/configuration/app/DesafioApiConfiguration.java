package br.com.thianolima.infrastructure.configuration.app;

import br.com.thianolima.core.provider.BuscarAnaliseRiscoPorId;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoLista;
import br.com.thianolima.core.provider.ProduzirComandoAnaliseRiscoMotor;
import br.com.thianolima.core.provider.SalvarAnaliseRisco;
import br.com.thianolima.core.usecase.BuscarUltimaEtapaAnaliseRiscoUseCase;
import br.com.thianolima.core.usecase.IniciarAnaliseRiscoUseCase;
import br.com.thianolima.core.usecase.ProcessarRetornoListaUseCase;
import br.com.thianolima.core.usecase.ProcessarRetornoMotorUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DesafioApiConfiguration {

    @Bean
    public IniciarAnaliseRiscoUseCase criarIniciarAnaliseRiscoUseCase(
            SalvarAnaliseRisco salvarAnaliseRisco,
            ProduzirComandoAnaliseRiscoLista produzirComandoAnaliseRiscoLista
    ){
        return new IniciarAnaliseRiscoUseCase(
                salvarAnaliseRisco,
                produzirComandoAnaliseRiscoLista
        );
    }

    @Bean
    public ProcessarRetornoListaUseCase criarProcessarRetornoListaUseCase(
            ProduzirComandoAnaliseRiscoMotor produzirComandoAnaliseRiscoMotor,
            SalvarAnaliseRisco salvarAnaliseRisco,
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ){
        return new ProcessarRetornoListaUseCase(
                produzirComandoAnaliseRiscoMotor,
                salvarAnaliseRisco,
                buscarAnaliseRiscoPorId
        );
    }

    @Bean
    public ProcessarRetornoMotorUseCase criarProcessarRetornoMotorUseCase(
            SalvarAnaliseRisco salvarAnaliseRisco,
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ){
        return new ProcessarRetornoMotorUseCase(
                salvarAnaliseRisco,
                buscarAnaliseRiscoPorId
        );
    }

    @Bean
    public BuscarUltimaEtapaAnaliseRiscoUseCase criarBuscarUltimaFaseAnaliseRiscoUseCase(
            BuscarAnaliseRiscoPorId buscarAnaliseRiscoPorId
    ){
        return new BuscarUltimaEtapaAnaliseRiscoUseCase(
                buscarAnaliseRiscoPorId
        );
    }

}
