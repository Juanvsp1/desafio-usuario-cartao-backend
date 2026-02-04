package com.juan.desafio.usuariocartao.repository;

import com.juan.desafio.usuariocartao.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório responsável pelas operações de banco relacionadas a Usuário.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
