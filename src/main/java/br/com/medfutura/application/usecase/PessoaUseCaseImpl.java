package br.com.medfutura.application.usecase;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;
import br.com.medfutura.application.exceptions.BadRequestException;
import br.com.medfutura.application.port.in.*;
import br.com.medfutura.application.port.out.*;
import br.com.medfutura.application.validations.PessoaValidator;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@ApplicationScoped
public class PessoaUseCaseImpl implements
        CreatePessoaUseCase, FindByIdPessoaUseCase, SearchPessoaUseCase, UpdatePessoaUseCase, DeletePessoaUseCase {

    private final CreatePessoaOutputPort createPessoaOutputPort;
    private final FindByIdOutputPort findByIdOutputPort;
    private final FindByApelidoOutputPort findByApelidoOutputPort;
    private final SearchPessoaOutputPort searchPessoaOutputPort;
    private final UpdatePessoaOutputPort updatePessoaOutputPort;
    private final DeletePessoaOutputPort deletePessoaOutputPort;

    @Override
    public PessoaResponse create(PessoaRequest request) {
        PessoaValidator.validate(request);
        PessoaValidator.validateUniqueApelido(findByApelidoOutputPort.execute(request.apelido()).orElse(null));

        return createPessoaOutputPort.save(request);
    }

    @Override
    public PessoaResponse execute(Long id) {
        PessoaResponse pessoa = findByIdOutputPort.execute(id).orElse(null);
        PessoaValidator.validateExists(pessoa, id);

        return pessoa;
    }

    @Override
    public List<PessoaResponse> search(String term) {
        PessoaValidator.validateTerm(term);

        return searchPessoaOutputPort.search(term);
    }

    @Override
    public PessoaResponse update(Long id, PessoaRequest request) {
        PessoaValidator.validate(request);

        PessoaResponse existing = findByIdOutputPort.execute(id).orElse(null);
        PessoaValidator.validateExists(existing, id);

        PessoaResponse foundByApelido = findByApelidoOutputPort.execute(request.apelido()).orElse(null);
        PessoaValidator.validateUniqueApelido(foundByApelido, id);

        return updatePessoaOutputPort.update(id, request);
    }

    @Override
    public void delete(Long id) {
        PessoaResponse existing = findByIdOutputPort.execute(id).orElse(null);
        PessoaValidator.validateDelete(existing, id);

        deletePessoaOutputPort.delete(id);
    }
}
