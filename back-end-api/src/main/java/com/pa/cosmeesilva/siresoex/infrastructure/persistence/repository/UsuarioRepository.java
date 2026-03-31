package com.pa.cosmeesilva.siresoex.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pa.cosmeesilva.siresoex.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByLogin(String login);

    boolean existsByLogin(String login);
}   