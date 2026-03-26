package com.pa.cosmeesilva.siresoex.dto;

import com.pa.cosmeesilva.siresoex.model.Perfil;

public record UsuarioResponseDTO(
    Long id,
    String login,
    String nome,
    String registroProfissional,
    Perfil perfil,
    String unidade
) {
}