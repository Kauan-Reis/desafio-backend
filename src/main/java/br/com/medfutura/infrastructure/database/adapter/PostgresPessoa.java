package br.com.medfutura.infrastructure.database.adapter;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;
import br.com.medfutura.application.port.out.*;
import br.com.medfutura.infrastructure.database.entity.PessoaEntity;
import br.com.medfutura.infrastructure.database.mapper.PessoaMapper;
import br.com.medfutura.infrastructure.database.repository.PanachePessoaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@RequiredArgsConstructor
public class PostgresPessoa implements
        CreatePessoaOutputPort,
        FindByIdOutputPort,
        FindByApelidoOutputPort,
        SearchPessoaOutputPort,
        UpdatePessoaOutputPort,
        DeletePessoaOutputPort {

    private final PanachePessoaRepository panacheRepository;
    private final PessoaMapper pessoaMapper;

    @Override
    @Transactional
    public PessoaResponse save(PessoaRequest request) {
        PessoaEntity entity = pessoaMapper.mapRequestToEntity(request);
        panacheRepository.persist(entity);

        return pessoaMapper.mapEntityToResponse(entity);
    }

    @Override
    public Optional<PessoaResponse> execute(Long id) {
        return panacheRepository.findByIdOptional(id)
                .map(pessoaMapper::mapEntityToResponse);
    }

    @Override
    public Optional<PessoaResponse> execute(String apelido) {
        return panacheRepository.findByApelido(apelido)
                .map(pessoaMapper::mapEntityToResponse);
    }

    @Override
    public List<PessoaResponse> search(String term) {
        return panacheRepository.searchByTerm(term).stream()
                .map(pessoaMapper::mapEntityToResponse)
                .toList();
    }

    @Override
    @Transactional
    public PessoaResponse update(Long id, PessoaRequest request) {
        PessoaEntity entity = panacheRepository.findById(id);

        entity.applyChanges(
                request.apelido(),
                request.nome(),
                LocalDate.parse(request.nascimento()),
                request.stack()
        );

        return pessoaMapper.mapEntityToResponse(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        panacheRepository.deleteById(id);
    }
}
