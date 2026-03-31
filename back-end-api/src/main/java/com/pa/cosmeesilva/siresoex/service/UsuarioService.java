package com.pa.cosmeesilva.siresoex.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pa.cosmeesilva.siresoex.model.Usuario;
import com.pa.cosmeesilva.siresoex.dto.UsuarioRequestDTO;
import com.pa.cosmeesilva.siresoex.dto.UsuarioResponseDTO;
import com.pa.cosmeesilva.siresoex.infrastructure.persistence.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    private final PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {

        if(usuarioRepository.existsByLogin(dto.login())){
            throw new RuntimeException("O login '" + dto.login() + "' já está cadastrado no sistema.");
        }

        Usuario usuario = new Usuario();
        usuario.setLogin(dto.login());
        
        // Criptografando a senha real (texto puro) em um Hash seguro
        String senhaCriptografada = passwordEncoder.encode(dto.senha());
        usuario.setSenha(senhaCriptografada);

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