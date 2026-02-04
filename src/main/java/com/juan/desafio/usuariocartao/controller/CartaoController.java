package com.juan.desafio.usuariocartao.controller;

import com.juan.desafio.usuariocartao.dto.CartaoRequestDTO;
import com.juan.desafio.usuariocartao.entity.Cartao;
import com.juan.desafio.usuariocartao.entity.TipoCartao;
import com.juan.desafio.usuariocartao.entity.Usuario;
import com.juan.desafio.usuariocartao.repository.CartaoRepository;
import com.juan.desafio.usuariocartao.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * Controller responsável pelas operações relacionadas aos cartões.
 *
 * Expõe endpoints REST para criação, listagem, ativação/inativação
 * e exclusão de cartões.
 */
@RestController
@RequestMapping("/cartoes")
@CrossOrigin(origins = "http://localhost:4200")
public class CartaoController {

    private final CartaoRepository cartaoRepository;
    private final UsuarioRepository usuarioRepository;

    public CartaoController(CartaoRepository cartaoRepository,
                            UsuarioRepository usuarioRepository) {
        this.cartaoRepository = cartaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Lista todos os cartões vinculados a um usuário específico.
     */
    @GetMapping("/usuario/{usuarioId}")
    public List<Cartao> listarPorUsuario(@PathVariable Long usuarioId) {
        return cartaoRepository.findByUsuario_Id(usuarioId);
    }

    /**
     * Cria um novo cartão associado a um usuário.
     */
    @PostMapping
    public Cartao criar(@RequestBody CartaoRequestDTO dto) {

        // Validação básica do usuário
        if (dto.getUsuarioId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "usuarioId é obrigatório"
            );
        }

        // Busca o usuário no banco
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Usuário não encontrado"
                ));

        // Montagem da entidade Cartão
        Cartao cartao = new Cartao();
        cartao.setNome(dto.getNome());
        cartao.setStatus(dto.getStatus());
        cartao.setTipoCartao(TipoCartao.valueOf(dto.getTipoCartao()));
        cartao.setUsuario(usuario);

        return cartaoRepository.save(cartao);
    }

    /**
     * Ativa ou inativa um cartão existente.
     */
    @PatchMapping("/{id}/status")
    public Cartao alterarStatus(
            @PathVariable Long id,
            @RequestBody CartaoRequestDTO dto
    ) {

        Cartao cartao = cartaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cartão não encontrado"
                ));

        cartao.setStatus(dto.getStatus());
        return cartaoRepository.save(cartao);
    }

    /**
     * Remove um cartão pelo seu ID.
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        cartaoRepository.deleteById(id);
    }
}
