package br.com.medfutura.application.port.out;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;

public interface UpdatePessoaOutputPort {
    PessoaResponse update(Long id, PessoaRequest request);
}
