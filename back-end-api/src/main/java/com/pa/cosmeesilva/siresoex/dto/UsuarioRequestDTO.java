package com.pa.cosmeesilva.siresoex.dto;

import jakarta.validation.constraints.NotBlank;
import com.pa.cosmeesilva.siresoex.model.Perfil;

public record UsuarioRequestDTO(
    @NotBlank String login,
    @NotBlank String senha,
    @NotBlank String nome,
    String registroProfissional,
    Perfil perfil,
    String unidade
) {
}