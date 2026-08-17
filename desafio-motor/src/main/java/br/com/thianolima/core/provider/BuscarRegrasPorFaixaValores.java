package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;

import java.math.BigDecimal;
import java.util.List;

public interface BuscarRegrasPorFaixaValores {
    List<Regra> executar(BigDecimal valorMinimo, BigDecimal valorMaximo, TipoTransacaoEnum tipoTransacao);
}
