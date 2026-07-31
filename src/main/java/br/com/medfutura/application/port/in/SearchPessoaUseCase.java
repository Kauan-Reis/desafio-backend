package br.com.medfutura.application.port.in;

import br.com.medfutura.application.dto.PessoaResponse;

import java.util.List;

public interface SearchPessoaUseCase {
    List<PessoaResponse> search(String term);
}
