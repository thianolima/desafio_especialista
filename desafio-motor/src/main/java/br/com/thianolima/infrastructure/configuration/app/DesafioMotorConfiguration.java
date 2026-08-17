package br.com.thianolima.infrastructure.configuration.app;

import br.com.thianolima.core.provider.*;
import br.com.thianolima.core.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DesafioMotorConfiguration {

    @Bean
    InserirRegraUseCase criarInserirRegraUseCase(
        SalvarRegra salvarRegra,
        BuscarRegraPorCondicao buscarRegraPorCondicao,
        BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores
    ){
        return new InserirRegraUseCase(
                salvarRegra,
                buscarRegraPorCondicao,
                buscarRegrasPorFaixaValores
        );
    }

    @Bean
    AlterarRegraUseCase criarAlterarRegraUseCase(
            SalvarRegra salvarRegra,
            BuscarRegraPorCondicao buscarRegraPorCondicao,
            BuscarRegrasPorFaixaValores buscarRegrasPorFaixaValores,
            BuscarRegraPorId buscarRegraPorId
    ){
        return new AlterarRegraUseCase(
                salvarRegra,
                buscarRegraPorCondicao,
                buscarRegrasPorFaixaValores,
                buscarRegraPorId
        );
    }

    @Bean
    ExcluirRegraUseCase criarExcluirRegraUseCase(
            BuscarRegraPorId buscarRegraPorId,
            ExcluirRegra excluirRegra
    ){
        return new ExcluirRegraUseCase(
                buscarRegraPorId,
                excluirRegra
        );
    }

    @Bean
    ListarRegrasUseCase criarListarRegrasUseCase(
            BuscarRegras buscarRegras
    ){
        return new ListarRegrasUseCase(
                buscarRegras
        );
    }

    @Bean
    ProcessarAnaliseRiscoMotorUseCase criarCalcularScoreUseCase(
            BuscarRegrasComTiposTransacao buscarRegrasComTiposTransacao,
            ProduzirRetornoAnaliseRiscoMotor produzirRetornoAnaliseRiscoMotor
    ){
        return new ProcessarAnaliseRiscoMotorUseCase(
                buscarRegrasComTiposTransacao,
                produzirRetornoAnaliseRiscoMotor
        );
    }
}
