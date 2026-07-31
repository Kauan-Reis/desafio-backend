package br.com.medfutura.application.port.out;

import br.com.medfutura.application.dto.PessoaResponse;

import java.util.Optional;

public interface FindByIdOutputPort {
    Optional<PessoaResponse> execute(Long id);
}
