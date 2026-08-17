package br.com.thianolima.entrypoint.api.response;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public class RegrasPorTipoTransacaoResponse {

    private final Map<TipoTransacaoEnum, List<RegraResponse>> regrasPorTipoTransacao;

    public RegrasPorTipoTransacaoResponse(List<Regra> regras){
        this.regrasPorTipoTransacao = regras.stream()
                .map(RegraResponse::new)
                .collect(Collectors.groupingBy(RegraResponse::getTipoTransacao));
    }
}
