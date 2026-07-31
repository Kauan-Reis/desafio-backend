package br.com.medfutura.domain.entity;

import java.time.LocalDate;
import java.util.List;

public record Pessoa(
        Long id,
        String apelido,
        String nome,
        LocalDate nascimento,
        List<String> stack
) {
}
