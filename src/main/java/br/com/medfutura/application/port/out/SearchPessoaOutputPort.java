package br.com.medfutura.application.port.out;

import br.com.medfutura.application.dto.PessoaResponse;

import java.util.List;

public interface SearchPessoaOutputPort {
    List<PessoaResponse> search(String term);
}
