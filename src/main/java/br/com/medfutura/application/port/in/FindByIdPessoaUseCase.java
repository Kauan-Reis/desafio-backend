package br.com.medfutura.application.port.in;

import br.com.medfutura.application.dto.PessoaResponse;

public interface FindByIdPessoaUseCase {
    PessoaResponse execute(Long id);
}
