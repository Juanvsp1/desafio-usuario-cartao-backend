package com.juan.desafio.usuariocartao.repository;

import com.juan.desafio.usuariocartao.entity.Cartao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositório responsável pelas operações de banco relacionadas a Cartão.
 */
public interface CartaoRepository extends JpaRepository<Cartao, Long> {

    /**
     * Busca todos os cartões de um usuário específico.
     */
    List<Cartao> findByUsuario_Id(Long usuarioId);
}
