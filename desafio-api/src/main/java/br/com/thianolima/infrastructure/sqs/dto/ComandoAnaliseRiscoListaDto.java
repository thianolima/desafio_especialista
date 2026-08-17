package br.com.thianolima.infrastructure.sqs.dto;

import br.com.thianolima.core.model.AnaliseRisco;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
public class ComandoAnaliseRiscoListaDto {
    UUID analiseId;
    String cpf;
    String ip;
    UUID deviceId;

    public ComandoAnaliseRiscoListaDto(AnaliseRisco analiseRisco){
        this.analiseId = analiseRisco.getAnaliseId();
        this.cpf = analiseRisco.getCpf();
        this.ip = analiseRisco.getIp();
        this.deviceId = analiseRisco.getDeviceId();
    }
}
