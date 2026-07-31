package br.com.medfutura.application.port.out;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;

public interface CreatePessoaOutputPort {
    PessoaResponse save(PessoaRequest request);
}
