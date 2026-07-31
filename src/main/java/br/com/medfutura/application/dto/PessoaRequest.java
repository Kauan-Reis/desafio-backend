package br.com.medfutura.application.dto;

import java.util.List;

public record PessoaRequest(
        String apelido,
        String nome,
        String nascimento,
        List<String> stack
) {
}
