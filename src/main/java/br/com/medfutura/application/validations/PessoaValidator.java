package br.com.medfutura.application.validations;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.dto.PessoaResponse;
import br.com.medfutura.application.exceptions.BadRequestException;
import br.com.medfutura.application.exceptions.NotFoundException;
import br.com.medfutura.application.exceptions.ValidationException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Objects;

public class PessoaValidator {

    private static final int APELIDO_MAX_LENGTH = 32;
    private static final int NOME_MAX_LENGTH = 100;
    private static final int STACK_ITEM_MAX_LENGTH = 32;

    public static void validate(PessoaRequest request) {
        if (Objects.isNull(request)) {
            throw new ValidationException("O corpo da requisição é obrigatório.");
        }

        validateApelido(request.apelido());
        validateNome(request.nome());
        validateNascimento(request.nascimento());
        validateStack(request.stack());
    }

    public static void validateApelido(String apelido) {
        if (apelido == null || apelido.isBlank()) {
            throw new ValidationException("apelido é obrigatório.");
        }
        if (apelido.length() > APELIDO_MAX_LENGTH) {
            throw new ValidationException("apelido deve ter no máximo " + APELIDO_MAX_LENGTH + " caracteres.");
        }
    }

    public static void validateNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ValidationException("nome é obrigatório.");
        }
        if (nome.length() > NOME_MAX_LENGTH) {
            throw new ValidationException("nome deve ter no máximo " + NOME_MAX_LENGTH + " caracteres.");
        }
    }

    public static LocalDate validateNascimento(String nascimento) {
        if (nascimento == null || nascimento.isBlank()) {
            throw new ValidationException("nascimento é obrigatório.");
        }

        try {
            return LocalDate.parse(nascimento);
        } catch (DateTimeParseException e) {
            throw new ValidationException("nascimento deve estar no formato AAAA-MM-DD.");
        }
    }

    public static void validateStack(List<String> stack) {
        if (stack == null) {
            return;
        }

        for (String item : stack) {
            if (item == null || item.isBlank()) {
                throw new ValidationException("cada elemento de stack é obrigatório.");
            }
            if (item.length() > STACK_ITEM_MAX_LENGTH) {
                throw new ValidationException("cada elemento de stack deve ter no máximo " + STACK_ITEM_MAX_LENGTH + " caracteres.");
            }
        }
    }

    public static void validateUniqueApelido(PessoaResponse found) {
        if (Objects.nonNull(found)) {
            throw new ValidationException("Já existe uma pessoa cadastrada com este apelido.");
        }
    }

    public static void validateUniqueApelido(PessoaResponse found, Long id) {
        if (Objects.nonNull(found) && !found.id().equals(id)) {
            throw new ValidationException("Já existe uma pessoa cadastrada com este apelido.");
        }
    }

    public static void validateExists(PessoaResponse pessoa, Long id) {
        if (Objects.isNull(pessoa)) {
            throw new NotFoundException("Pessoa com id " + id + " não encontrada.");
        }
    }

    public static void validateDelete(PessoaResponse pessoa, Long id) {
        if (Objects.isNull(pessoa)) {
            throw new BadRequestException("Pessoa com id " + id + " não encontrada.");
        }
    }

    public static void validateTerm(String term) {
        if (term == null || term.isBlank()) {
            throw new BadRequestException("Termo não informado.");
        }
    }
}