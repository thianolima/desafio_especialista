package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.AnaliseRisco;
import br.com.thianolima.core.model.SituacaoAnaliseRiscoEnum;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class AnaliseRiscoResponse {
    UUID analiseId;
    SituacaoAnaliseRiscoEnum situacao;
    Instant dataHoraEvento;

    public AnaliseRiscoResponse(AnaliseRisco analiseRisco){
        this.analiseId = analiseRisco.getAnaliseId();
        this.situacao = analiseRisco.getSituacao();
        this.dataHoraEvento = analiseRisco.getDataHoraEvento();
    }
}
