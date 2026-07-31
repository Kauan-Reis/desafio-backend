package br.com.medfutura.application.dto;

import java.util.List;

public record PessoaResponse(
        Long id,
        String apelido,
        String nome,
        String nascimento,
        List<String> stack
) {
}
