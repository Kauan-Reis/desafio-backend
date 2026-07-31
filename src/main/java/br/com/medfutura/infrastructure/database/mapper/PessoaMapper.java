package br.com.medfutura.infrastructure.database.mapper;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;
import br.com.medfutura.domain.entity.Pessoa;
import br.com.medfutura.infrastructure.database.entity.PessoaEntity;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class PessoaMapper {

    public Pessoa mapEntityToDomain(PessoaEntity entity) {
        return new Pessoa(
                entity.getId(),
                entity.getApelido(),
                entity.getNome(),
                entity.getNascimento(),
                entity.getStack()
        );
    }

    public PessoaResponse mapDomainToResponse(Pessoa pessoa) {
        return new PessoaResponse(
                pessoa.id(),
                pessoa.apelido(),
                pessoa.nome(),
                pessoa.nascimento() != null ? pessoa.nascimento().toString() : null,
                pessoa.stack()
        );
    }

    public PessoaResponse mapEntityToResponse(PessoaEntity entity) {
        return mapDomainToResponse(mapEntityToDomain(entity));
    }

    public PessoaEntity mapRequestToEntity(PessoaRequest request) {
        List<String> stack = request.stack() != null ? request.stack() : Collections.emptyList();

        return PessoaEntity.builder()
                .apelido(request.apelido())
                .nome(request.nome())
                .nascimento(LocalDate.parse(request.nascimento()))
                .stack(stack)
                .build();
    }
}
