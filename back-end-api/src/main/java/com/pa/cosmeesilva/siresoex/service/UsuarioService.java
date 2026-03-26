package com.pa.cosmeesilva.siresoex.service;

import org.springframework.stereotype.Service;
import com.pa.cosmeesilva.siresoex.repository.UsuarioRepository;
import com.pa.cosmeesilva.siresoex.model.Usuario;
import com.pa.cosmeesilva.siresoex.dto.UsuarioRequestDTO;
import com.pa.cosmeesilva.siresoex.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setLogin(dto.login());
        usuario.setSenha(dto.senha()); // Futuramente aplicaremos BCrypt aqui
        usuario.setNome(dto.nome());
        usuario.setPerfil(dto.perfil());
        usuario.setUnidade(dto.unidade());
        usuario.setRegistroProfissional(dto.registroProfissional());

        Usuario salvo = usuarioRepository.save(usuario);
        return new UsuarioResponseDTO(
            salvo.getId(),
            salvo.getLogin(), 
            salvo.getNome(),
            salvo.getRegistroProfissional(),
            salvo.getPerfil(), 
            salvo.getUnidade());
    }
}