package com.pa.cosmeesilva.siresoex.infrastructure.exception;

import java.time.LocalDateTime;

public record ErroRespostaDTO(
    LocalDateTime timestamp,
    int status,
    String erro,
    String mensagem,
    String path
) {

}
