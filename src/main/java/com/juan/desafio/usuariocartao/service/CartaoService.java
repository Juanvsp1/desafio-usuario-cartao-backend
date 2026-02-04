package com.juan.desafio.usuariocartao.service;

import com.juan.desafio.usuariocartao.entity.Cartao;
import com.juan.desafio.usuariocartao.entity.Usuario;
import com.juan.desafio.usuariocartao.repository.CartaoRepository;
import com.juan.desafio.usuariocartao.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de serviço responsável pela regra de negócio dos cartões.
 */
@Service
public class CartaoService {

    private final CartaoRepository cartaoRepository;
    private final UsuarioRepository usuarioRepository;

    public CartaoService(CartaoRepository cartaoRepository, UsuarioRepository usuarioRepository) {
        this.cartaoRepository = cartaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Cria um cartão vinculado a um usuário.
     */
    public Cartao criarCartao(Long usuarioId, Cartao cartao) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        cartao.setUsuario(usuario);
        cartao.setStatus(true);

        return cartaoRepository.save(cartao);
    }

    /**
     * Lista cartões por usuário.
     */
    public List<Cartao> listarPorUsuario(Long usuarioId) {
        return cartaoRepository.findByUsuario_Id(usuarioId);
    }

    /**
     * Remove um cartão.
     */
    public void removerCartao(Long cartaoId) {
        cartaoRepository.deleteById(cartaoId);
    }

    /**
     * Alterna o status do cartão (ativo/inativo).
     */
    public Cartao alterarStatus(Long cartaoId) {
        Cartao cartao = cartaoRepository.findById(cartaoId)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));

        cartao.setStatus(!cartao.getStatus());
        return cartaoRepository.save(cartao);
    }
}
