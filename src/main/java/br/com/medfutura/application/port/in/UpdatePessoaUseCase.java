package br.com.medfutura.application.port.in;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;

public interface UpdatePessoaUseCase {
    PessoaResponse update(Long id, PessoaRequest request);
}
