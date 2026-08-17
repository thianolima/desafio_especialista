package br.com.thianolima.core.provider;

import br.com.thianolima.core.model.ListaPermissivaRestritiva;

import java.util.List;
import java.util.UUID;

public interface BuscarListaPermissivaRestritiva {

    List<ListaPermissivaRestritiva> executar(String cpf, String ip, UUID device);
}
