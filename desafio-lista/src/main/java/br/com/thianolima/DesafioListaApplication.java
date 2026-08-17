package br.com.thianolima;

import br.com.thianolima.core.model.ListaPermissivaRestritiva;
import br.com.thianolima.core.usecase.ProcessarAnaliseRiscoListaUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.UUID;

@Slf4j
@SpringBootApplication
public class DesafioListaApplication {
    public static void main(String[] args) {
        SpringApplication.run(DesafioListaApplication.class, args);
    }
}
