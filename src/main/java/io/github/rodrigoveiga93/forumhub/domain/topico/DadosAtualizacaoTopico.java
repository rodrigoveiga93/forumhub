package io.github.rodrigoveiga93.forumhub.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoTopico(@NotNull Long id,
                                     String titulo,
                                     String mensagem,
                                     StatusTopico status) {
}
