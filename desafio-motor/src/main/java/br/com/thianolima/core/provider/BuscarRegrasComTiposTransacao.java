package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;

import java.util.List;

public interface BuscarRegrasComTiposTransacao {
    List<Regra> executar(List<TipoTransacaoEnum> tiposTransacao);
}
