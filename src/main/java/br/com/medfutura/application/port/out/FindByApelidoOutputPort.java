package br.com.medfutura.application.port.out;

import br.com.medfutura.application.dto.PessoaResponse;

import java.util.Optional;

public interface FindByApelidoOutputPort {
    Optional<PessoaResponse> execute(String apelido);
}
