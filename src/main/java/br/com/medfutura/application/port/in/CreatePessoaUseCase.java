package br.com.medfutura.application.port.in;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;

public interface CreatePessoaUseCase {
    PessoaResponse create(PessoaRequest request);
}
